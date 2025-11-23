package Controllers;

import Main_Classes.User;
import DB_Connectors.UserRepository;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

public class UserService {
    
    private final UserRepository userRepository = new UserRepository();

    // -----------------------------------------------------------
    // FR-1: REGISTRATION LOGIC
    // -----------------------------------------------------------

    /**
     * FR-1: Orchestrates the full user registration process.
     * @param user The User object containing the plaintext password.
     */
    public void registerNewUser(User user) throws Exception {
        
        // --- 1. Validation (FR-1: Email Uniqueness) ---
        if (!userRepository.isEmailUnique(user.getEmail())) {
            throw new Exception("Registration failed: This email is already in use.");
        }
        
        // --- 2. Security (Hashing the Password) ---
        String hashedPassword = hashPassword(user.getPassword());
        user.setPassword(hashedPassword);
        
        // Set default role ID for new users
        user.setRoleId(1);
        
        // --- 3. Orchestration (Saving to DB) ---
        try {
            int newId = userRepository.insertNewUser(user);
            System.out.println("New User registered successfully with ID: " + newId);
        } catch (SQLException e) {
            throw new Exception("Registration failed due to an internal database error.", e);
        }
    }
    
    // -----------------------------------------------------------
    // FR-3: LOGIN LOGIC
    // -----------------------------------------------------------

    /**
     * FR-3: Authenticates a user by comparing the plaintext password with the stored hash.
     * @param email The user's login email.
     * @param plaintextPassword The password entered by the user.
     * @return The authenticated User object if successful, or null if credentials fail.
     */
    public User loginUser(String email, String plaintextPassword) throws Exception {
        
        // 1. Get the stored user data (including the HASH) from the Repository
        User storedUser = userRepository.findUserByEmail(email);

        // 2. Check if the user exists
        if (storedUser == null) {
            throw new Exception("Login failed: Invalid email or password.");
        }
        
        // 3. SECURE HASH COMPARISON
        boolean passwordMatches = checkPassword(plaintextPassword, storedUser.getPassword());

        if (passwordMatches) {
            return storedUser;
        } else {
            throw new Exception("Login failed: Invalid email or password.");
        }
    }

    // -----------------------------------------------------------
    // HELPER METHODS
    // -----------------------------------------------------------

    /**
     * Hash a password using SHA-256. Replace with BCrypt (jBCrypt) or Spring Security PasswordEncoder in production.
     */
    private String hashPassword(String plaintextPassword) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest(plaintextPassword.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashed) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return Integer.toHexString(plaintextPassword.hashCode());
        }
    }
    
    /**
     * Compare plaintext password to stored hash (SHA-256 here).
     */
    private boolean checkPassword(String plaintext, String storedHash) {
        return storedHash != null && storedHash.equals(hashPassword(plaintext));
    }
}
