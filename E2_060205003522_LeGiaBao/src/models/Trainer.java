package models;

public class Trainer extends User {
    public Trainer(String id, String name, String password) {
        super(id, name, password, "TRAINER");
    }
}