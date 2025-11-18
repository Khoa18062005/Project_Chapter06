import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;  // Add import này

public class UserDB {
    private static final String FILE_PATH = "users.txt";
    private static final Logger LOGGER = Logger.getLogger(UserDB.class.getName());  // Logger instance

    public static void insert(User user) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(user.getEmail() + "," + user.getFirstName() + "," + user.getLastName());
            writer.newLine();
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error inserting user: " + user.getEmail(), e);  // Log với message và exception
        }
    }
}