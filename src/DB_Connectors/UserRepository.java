package DB_Connectors;

// Package: meal_planner.repository.user (or DB_controller/user)
import Main_Classes.User;
import java.sql.*;

public class UserRepository {

    // ... isEmailUnique(String email) method is here ...

    /**
     * Inserts a new User (Customer) record into the USER table.
     * @param user The User object containing all registration data.
     * @return The generated User_ID (Primary Key).
     */
    public int insertNewUser(User user) throws SQLException {
        // quote/escape table name if needed for your DB (example uses "USER" quoted for Postgres)
        String sql = "INSERT INTO \"USER\" (Name, Password, DOB, Phone_number, email, Photo, Address, Role_id, weight, height, GYM_Days, weight_goal, duration, Cal_per_day) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int generatedId = -1;

        try (
            Connection conn = DB_connector.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            statement.setString(1, user.getName());
            statement.setString(2, user.getPassword()); // Password is already hashed by UserService before being passed here

            if (user.getDob() != null) {
                statement.setDate(3, new java.sql.Date(user.getDob().getTime()));
            } else {
                statement.setNull(3, Types.DATE);
            }

            statement.setString(4, user.getPhoneNumber());
            statement.setString(5, user.getEmail());
            statement.setString(6, user.getPhoto());
            statement.setString(7, user.getAddress());
            statement.setInt(8, user.getRoleId());

            // If weight/height/gymDays/duration/calPerDay may be null use setObject or setNull:
            if (user.getWeight() != null) statement.setInt(9, user.getWeight()); else statement.setNull(9, Types.INTEGER);
            if (user.getHeight() != null) statement.setInt(10, user.getHeight()); else statement.setNull(10, Types.INTEGER);
            if (user.getGymDays() != null) statement.setInt(11, user.getGymDays()); else statement.setNull(11, Types.INTEGER);

            statement.setString(12, user.getWeightGoal());

            if (user.getDuration() != null) statement.setInt(13, user.getDuration()); else statement.setNull(13, Types.INTEGER);
            if (user.getCalPerDay() != null) statement.setInt(14, user.getCalPerDay()); else statement.setNull(14, Types.INTEGER);

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                    user.setUserId(generatedId);
                } else {
                    throw new SQLException("Creating user failed, no ID obtained.");
                }
            }
        }
        return generatedId;
    }

    // Add this method:
    public boolean isEmailUnique(String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM \"USER\" WHERE email = ?";
        try (
            Connection conn = DB_connector.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int count = rs.getInt(1);
                    return count == 0; // true => unique (not present)
                }
            }
        }
        return true;
    }
    public User findUserByEmail(String email) throws SQLException {
        try (Connection conn = DB_connector.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM \"USER\" WHERE email = ?")) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setName(rs.getString("name"));
                    user.setPassword(rs.getString("password"));
                    user.setEmail(rs.getString("email"));
                    user.setPhoneNumber(rs.getString("phone_number"));
                    user.setDob(rs.getDate("dob"));
                    user.setAddress(rs.getString("address"));
                    user.setPhoto(rs.getString("photo"));
                    user.setRoleId(rs.getInt("role_id"));
                    
                    // Handle nullable Integer fields
                    if (rs.getObject("weight") != null) {
                        user.setWeight(rs.getInt("weight"));
                    }
                    if (rs.getObject("height") != null) {
                        user.setHeight(rs.getInt("height"));
                    }
                    if (rs.getObject("gym_days") != null) {
                        user.setGymDays(rs.getInt("gym_days"));
                    }
                    
                    user.setWeightGoal(rs.getString("weight_goal"));
                    
                    if (rs.getObject("duration") != null) {
                        user.setDuration(rs.getInt("duration"));
                    }
                    if (rs.getObject("cal_per_day") != null) {
                        user.setCalPerDay(rs.getInt("cal_per_day"));
                    }
                    
                    return user;
                }
            }
        }
        return null;
    }
}


// NOTE: Password hashing is performed in the service layer (UserService.hashPassword)