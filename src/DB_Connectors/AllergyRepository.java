package DB_Connectors;
    // Package: meal_planner.DB_Connectors
import java.sql.*;
import java.util.List;

import Main_Classes.Allergies;

public class AllergyRepository {

    /**
     * Finds all Allergies for a specific User (R in CRUD).
     * This queries the intermediary 'User allergy' table.
     * @param userId The ID of the user.
     * @return A List of Allergy objects.
     */
    public List<Allergies> findByUserId(int userId) throws SQLException {
        // SQL: Join Allergies and User allergy tables
        String sql = "SELECT a.id, a.name FROM allergies a " +
                     "JOIN User_allergy ua ON a.id = ua.allergies_id " +
                     "WHERE ua.user_id = ?";
        
        // JDBC execution logic here...
        // ... execute query ...
        // ... map ResultSet to List<Allergies> ...
        return null; 
    }
    
    /**
     * Saves a new Allergy link for a User (C in CRUD).
     * This inserts into the intermediary 'User allergy' table.
     * @param userId The user's ID.
     * @param allergyId The ID of the allergy to link.
     */
    public void addAllergyToUser(int userId, int allergyId) throws SQLException {
        String sql = "INSERT INTO User_allergy (user_id, allergies_id) VALUES (?, ?)";
        
        try (
            Connection conn = DB_connector.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);
        ) {
            statement.setInt(1, userId);
            statement.setInt(2, allergyId);
            statement.executeUpdate();
        }
    }
}

