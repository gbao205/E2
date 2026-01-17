package models;

public abstract class User {
    protected String id;
    protected String name;
    protected String password;
    protected String role;

    public User(String id, String name, String password, String role) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.role = role;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    // Phương thức chuyển đổi đối tượng thành chuỗi để lưu vào file CSV
    public String toCSV() {
        return id + "," + name + "," + password + "," + role;
    }
}