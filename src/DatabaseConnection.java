
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {

    public static Connection getConnection() throws Exception {

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        // Use db.properties when running locally
        if (url == null || user == null || password == null) {

            Properties properties = new Properties();

            try (FileInputStream file =
                    new FileInputStream("db.properties")) {

                properties.load(file);
            }

            url = properties.getProperty("db.url");
            user = properties.getProperty("db.user");
            password = properties.getProperty("db.password");
        }

        return DriverManager.getConnection(url, user, password);
    }
}
