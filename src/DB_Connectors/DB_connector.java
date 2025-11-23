package DB_Connectors;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple DB connector helper. Update URL/credentials for your environment.
 */
public class DB_connector {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/meal_planner";
        String user = "your_db_user";
        String pass = "your_db_password";
        return DriverManager.getConnection(url, user, pass);
    }
}
