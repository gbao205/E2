package models;

public class Admin extends User {
    // Constructor của Admin
    public Admin(String id, String name, String password) {
        super(id, name, password, "ADMIN");
    }

    public void showMenu() {
        System.out.println("--- MENU ADMIN ---");
        System.out.println("1. Quản lý hội viên");
        System.out.println("2. Xem doanh thu");
    }
}