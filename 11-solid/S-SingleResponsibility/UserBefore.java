package solid.srp;

public class UserBefore {
    private String name;
    private String email;

    public UserBefore(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }

    // VIOLATION: The User class should not be responsible for persistence
    public void saveToDatabase() {
        System.out.println("Saving user " + name + " to database...");
    }
}
