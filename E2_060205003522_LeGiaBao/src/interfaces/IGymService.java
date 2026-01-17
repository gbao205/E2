package interfaces;
import models.User;

public interface IGymService {
    void loadData();
    User login(String id, String password);
    void addMember(String id, String name, String pass, String type);
    void deleteUser(String id);
    void assignWorkout(String memberId, String plan);
    void markAttendance(String memberId); 
    void showRevenue();       // Doanh thu 
    void showMemberStatus();  // Active/Expired
    void showTopMember();     // Top performing
}