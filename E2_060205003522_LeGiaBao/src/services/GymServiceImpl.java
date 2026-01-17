package services;
import interfaces.IGymService;
import models.*;
import java.io.*;
import java.util.*;

public class GymServiceImpl implements IGymService {
    private List<User> users = new ArrayList<>();
    private final String FILE_PATH = "data/users.csv"; 

    @Override
    public void loadData() {
        users.clear();
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) continue;

                String id = parts[0]; String name = parts[1];
                String pass = parts[2]; String role = parts[3];

                if (role.equals("ADMIN")) users.add(new Admin(id, name, pass));
                else if (role.equals("TRAINER")) users.add(new Trainer(id, name, pass));
                else if (role.equals("MEMBER")) {
                    String type = (parts.length > 4) ? parts[4] : "Monthly";
                    boolean active = (parts.length > 5) && Boolean.parseBoolean(parts[5]);
                    String plan = (parts.length > 6) ? parts[6] : "None";
                    // Đọc số buổi tập (cột số 7), nếu không có thì bằng 0
                    int count = (parts.length > 7) ? Integer.parseInt(parts[7]) : 0;
                    
                    users.add(new Member(id, name, pass, type, active, plan, count));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (User u : users) pw.println(u.toCSV());
        } catch (IOException e) { e.printStackTrace(); }
    }

    @Override
    public User login(String id, String password) {
        for (User u : users) if (u.getId().equals(id) && u.getPassword().equals(password)) return u;
        return null;
    }
    
    @Override
    public void addMember(String id, String name, String pass, String type) {
        users.add(new Member(id, name, pass, type, true, "Chua co", 0));
        saveData();
    }
    
    @Override
    public void deleteUser(String id) {
        if(users.removeIf(u -> u.getId().equals(id))) saveData();
    }

    @Override
    public void assignWorkout(String memberId, String plan) {
         for (User u : users) {
            if (u instanceof Member && u.getId().equals(memberId)) {
                ((Member) u).setWorkoutPlan(plan);
                saveData();
                return;
            }
        }
    }

    @Override
    public void markAttendance(String memberId) {
        for (User u : users) {
            if (u instanceof Member && u.getId().equals(memberId)) {
                ((Member) u).addAttendance(); // Tăng số buổi
                saveData(); // Lưu ngay vào file
                System.out.println("-> Diem danh thanh cong! Tong buoi: " + ((Member) u).getAttendanceCount());
                return;
            }
        }
        System.out.println("-> Khong tim thay Member!");
    }

    @Override
    public void showRevenue() {
        double total = 0;
        for (User u : users) {
            if (u instanceof Member) {
                String type = ((Member) u).getSubscriptionType();
                if ("Monthly".equalsIgnoreCase(type)) total += 500;
                else if ("Yearly".equalsIgnoreCase(type)) total += 5000;
            }
        }
        System.out.println("-> Tong doanh thu: " + total + "$");
    }

    @Override
    public void showMemberStatus() { 
        int active = 0, expired = 0;
        for (User u : users) {
            if (u instanceof Member) {
                if (((Member) u).isActive()) active++;
                else expired++;
            }
        }
        System.out.println("-> Active: " + active + " | Expired: " + expired);
    }

    @Override
    public void showTopMember() { 
        Member top = null;
        for (User u : users) {
            if (u instanceof Member) {
                Member m = (Member) u;
                if (top == null || m.getAttendanceCount() > top.getAttendanceCount()) {
                    top = m;
                }
            }
        }
        if (top != null) System.out.println("-> TOP MEMBER: " + top.getName() + " (" + top.getAttendanceCount() + " buoi)");
    }
}