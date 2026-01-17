import interfaces.IGymService;
import services.GymServiceImpl;
import models.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        IGymService system = new GymServiceImpl();
        system.loadData();
        
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n=== Gym Management System (GMS) ===");
            System.out.print("1. Dang nhap | 0. Thoat: ");
            String choice = sc.nextLine();
            
            if (choice.equals("0")) break;
            if (choice.equals("1")) {
                System.out.print("ID: "); String id = sc.nextLine();
                System.out.print("Pass: "); String pass = sc.nextLine();
                
                User user = system.login(id, pass);
                if (user != null) {
                    System.out.println("Xin chao " + user.getName());
                    // Menu phân quyền
                    if (user instanceof Admin) showAdminMenu(sc, system);
                    else if (user instanceof Trainer) showTrainerMenu(sc, system);
                    else if (user instanceof Member) showMemberMenu((Member) user);
                } else {
                    System.out.println("Dang nhap that bai!");
                }
            }
        }
    }

    private static void showAdminMenu(Scanner sc, IGymService system) {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Them Member (Add Member)");
            System.out.println("2. Xoa User (Delete User)");
            System.out.println("3. Bao cao Doanh thu (Revenue)");
            System.out.println("4. Thong ke Goi tap (Active/Expired)");
            System.out.println("5. Top Hoi vien (Top Performing)");
            System.out.println("0. Dang xuat (Logout)");
            System.out.print(">> Chon chuc nang: ");

            String c = sc.nextLine();

            if (c.equals("0")) {
                return;
            }

            switch (c) {
                case "1":
                    System.out.print("Nhap ID: "); String id = sc.nextLine();
                    System.out.print("Ten: "); String name = sc.nextLine();
                    System.out.print("Pass: "); String p = sc.nextLine();
                    System.out.print("Goi (Monthly/Yearly): "); String t = sc.nextLine();
                    system.addMember(id, name, p, t);
                    System.out.println("Da them member thanh cong!");
                    break;
                case "2":
                    System.out.print("Nhap ID can xoa: ");
                    system.deleteUser(sc.nextLine());
                    System.out.println("Da xoa user thanh cong!");
                    break;
                case "3":
                    system.showRevenue();
                    break;
                case "4":
                    // Gọi hàm thống kê Active/Expired
                    system.showMemberStatus();
                    break;
                case "5":
                    // Gọi hàm tìm người tập nhiều nhất
                    system.showTopMember();
                    break;
                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai!");
            }
        }
    }

    private static void showTrainerMenu(Scanner sc, IGymService system) {
        while (true) {
            System.out.println("\n--- TRAINER MENU ---");
            System.out.println("1. Gan lich tap (Assign Workout)");
            System.out.println("2. Diem danh Hoi vien (Mark Attendance)");
            System.out.println("0. Dang xuat (Logout)");
            System.out.print(">> Chon chuc nang: ");

            String c = sc.nextLine();
            if (c.equals("0")) return;

            switch (c) {
                case "1":
                    // Gán lịch tập
                    System.out.print("Nhap ID Member: ");
                    String id = sc.nextLine();
                    System.out.print("Nhap bai tap (Workout Plan): ");
                    String plan = sc.nextLine();
                    system.assignWorkout(id, plan);
                    System.out.println("Da gan lich tap cho " + id);
                    break;

                case "2":
                    // Điểm danh
                    System.out.print("Nhap ID Member di tap: ");
                    String attId = sc.nextLine();
                    system.markAttendance(attId);
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }

    private static void showMemberMenu(Member m) {
        System.out.println("Thong tin cua ban: " + m.toString());
    }
}