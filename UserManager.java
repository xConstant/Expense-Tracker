import java.util.*;

public class UserManager {

    private static final String USERS_FILE = "data/users.txt";

    public UserManager() {
        FileManager.ensureFileExists(USERS_FILE);
    }

    public boolean register(String username, String password) {
        if (findUser(username) != null) {
            System.out.println("Username already exists.");
            return false;
        }
        User newUser = new User(username, password);
        FileManager.appendLine(USERS_FILE, newUser.toString());
        System.out.println("Registration successful!");
        return true;
    }

    public User login(String username, String password) {
        User user = findUser(username);
        if (user == null) {
            System.out.println("Username not found.");
            return null;
        }
        if (!user.getPassword().equals(password)) {
            System.out.println("Incorrect password.");
            return null;
        }
        System.out.println("Login successful! Welcome, " + username + "!");
        return user;
    }

    private User findUser(String username) {
        List<String> lines = FileManager.readLines(USERS_FILE);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 2 && parts[0].equalsIgnoreCase(username)) {
                return new User(parts[0], parts[1]);
            }
        }
        return null;
    }
}