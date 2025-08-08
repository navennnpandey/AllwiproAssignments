package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.FileReader;

public class DBConnectionUtil {
    private static Connection connection;

    public static Connection getConnection() {
        try {
            Properties props = new Properties();
            props.load(new FileReader("db.properties"));

            String url = props.getProperty("url");
            String user = props.getProperty("user");
            String password = props.getProperty("password");

            connection = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }
}