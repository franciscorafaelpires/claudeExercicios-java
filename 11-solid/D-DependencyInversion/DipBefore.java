package solid.dip;

class MySQLConnection {
    public void connect() { System.out.println("Connected to MySQL..."); }
}

class PasswordReminder {
    private MySQLConnection dbConnection;

    public PasswordReminder() {
        // VIOLATION: PasswordReminder depends on a concrete implementation (MySQLConnection)
        this.dbConnection = new MySQLConnection();
    }

    public void remindPassword() {
        dbConnection.connect();
        System.out.println("Password reminder sent...");
    }
}

public class DipBefore {
    public static void main(String[] args) {
        PasswordReminder reminder = new PasswordReminder();
        reminder.remindPassword();
    }
}
