package model;

public class Admin extends User {

    public Admin() {

    }

    public Admin(String userId, String name, String email) {
        super(userId, name, email);
    }

    @Override
    public String toString() {
        return "Admin\n" + super.toString();
    }
}