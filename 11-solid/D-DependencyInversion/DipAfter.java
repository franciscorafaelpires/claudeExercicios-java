package solid.dip;

interface DbConnection {
    void connect();
}

class MySQLConnection implements DbConnection {
    public void connect() { System.out.println("Connected to MySQL..."); }
}

class MongoConnection implements DbConnection {
    public void connect() { System.out.println("Connected to MongoDB..."); }
}

class PasswordReminder {
    private DbConnection dbConnection;

    // DIP: Depend on abstraction (DbConnection), not concrete implementation
    public PasswordReminder(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public void remindPassword() {
        dbConnection.connect();
        System.out.println("Password reminder sent...");
    }
}

public class DipAfter {
    public static void main(String[] args) {
        DbConnection mysql = new MySQLConnection();
        PasswordReminder reminder1 = new PasswordReminder(mysql);
        reminder1.remindPassword();

        DbConnection mongo = new MongoConnection();
        PasswordReminder reminder2 = new PasswordReminder(mongo);
        reminder2.remindPassword();
    }
}
