package solid.srp;

class User {
    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
}

class UserRepository {
    public void save(User user) {
        System.out.println("Saving user " + user.getName() + " to database...");
    }
}

public class UserAfter {
    public static void main(String[] args) {
        User user = new User("Francisco", "francisco@example.com");
        UserRepository repository = new UserRepository();
        repository.save(user);
    }
}
