package airport;
import java.sql.Connection;
import java.sql.DriverManager;
import java.nio.file.Files;
import java.nio.file.Path;
public class DBConnection {
    private static final Path DATABASE = Path.of(
        System.getProperty("user.home"),
        ".aerocontrol",
        "aerocontrol.db"
    );
    public static Connection getConnection() throws Exception {

        Files.createDirectories(DATABASE.getParent());

        return DriverManager.getConnection(
            "jdbc:sqlite:" + DATABASE.toAbsolutePath()
        );
    }
}