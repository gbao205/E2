package models;

public class Member extends User {
    private String subscriptionType;
    private boolean isActive;
    private String workoutPlan;
    private int attendanceCount; 

    // Constructor
    public Member(String id, String name, String password, String subscriptionType, boolean isActive, String workoutPlan, int attendanceCount) {
        super(id, name, password, "MEMBER");
        this.subscriptionType = subscriptionType;
        this.isActive = isActive;
        this.workoutPlan = workoutPlan;
        this.attendanceCount = attendanceCount;
    }

    public int getAttendanceCount() { return attendanceCount; }
    public void addAttendance() { this.attendanceCount++; } 
    
    public String getSubscriptionType() { return subscriptionType; }
    public boolean isActive() { return isActive; }

    public String getWorkoutPlan() { return workoutPlan; }
    public void setWorkoutPlan(String workoutPlan) { this.workoutPlan = workoutPlan; }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + subscriptionType + "," + isActive + "," + workoutPlan + "," + attendanceCount;
    }

    @Override
    public String toString() {
        return "Hoi vien: " + name + " | Goi: " + subscriptionType + " | So buoi tap: " + attendanceCount;
    }
}