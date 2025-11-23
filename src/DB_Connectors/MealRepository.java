package DB_Connectors;

// Package: meal_planner.DB_Connectors
import Main_Classes.Meal;
import java.sql.*;
import java.util.List;

public class MealRepository {

    /**
     * FR-12 Implementation: Retrieves all meals EXCEPT those containing a user's known allergens.
     * @param userId The ID of the currently logged-in customer.
     * @return A List of safe Meal objects.
     */
    public List<Meal> findSafeMealsByUserId(int userId) throws SQLException {
        // Zatoona SQL: We use a subquery (or NOT IN) to find all *unsafe* meal IDs first, 
        // and then select only the meals whose IDs are NOT in that unsafe list.
        
        String sql = "SELECT m.* FROM Meals m " +
                     "WHERE m.meal_ID NOT IN (" +
                     "    SELECT ma.Meal_ID FROM Meal_Allergen ma " +
                     "    WHERE ma.Allergy_ID IN (" +
                     "        SELECT ua.allergies_id FROM User_allergy ua WHERE ua.user_id = ?" +
                     "    )" +
                     ")";
        
        // JDBC execution logic here...
        // 1. Prepare statement, setting the userId parameter (for the innermost query).
        // 2. Execute query and map the ResultSet back to List<Meal>.
        
        return null; 
    }

    public Meal getMealById(int mealId) throws SQLException {
        try (Connection conn = DB_connector.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM Meal WHERE meal_id = ?")) {
            ps.setInt(1, mealId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Meal meal = new Meal();
                    meal.setMealId(rs.getInt("meal_id"));
                    meal.setMealName(rs.getString("meal_name"));
                    meal.setDescription(rs.getString("description"));
                    return meal;
                }
            }
        }
        return null;
    }

    public void insertMeal(Meal meal) throws SQLException {
        try (Connection conn = DB_connector.getConnection();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO Meal (meal_name, description) VALUES (?, ?)")) {
            ps.setString(1, meal.getMealName());
            ps.setString(2, meal.getDescription());
            ps.executeUpdate();
        }
    }
   
        
}