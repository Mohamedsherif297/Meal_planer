package Main_Classes;

import java.util.Date; 

public class User {
    private int userId;
    private int roleId;         // FK: Must be set to a default value (e.g., 1 for 'Customer') on registration
    private String name;
    private String password;    // HASHED password
    private String email;       // Unique
    private String phoneNumber; 
    private Date dob;
    private String address;
    private String photo;       // URL to the file
    private Integer weight;
    private Integer height;
    private Integer gymDays;
    private String weightGoal;
    private Integer calPerDay;
    private Integer duration;
    
    public User() {}

    // Basic getters/setters used by UserRepository
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getRoleId() { return roleId; }
    public void setRoleId(int roleId) { this.roleId = roleId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }

    public Integer getWeight() { return weight; }
    public void setWeight(Integer weight) { this.weight = weight; }

    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }

    public Integer getGymDays() { return gymDays; }
    public void setGymDays(Integer gymDays) { this.gymDays = gymDays; }

    public String getWeightGoal() { return weightGoal; }
    public void setWeightGoal(String weightGoal) { this.weightGoal = weightGoal; }

    public Integer getCalPerDay() { return calPerDay; }
    public void setCalPerDay(Integer calPerDay) { this.calPerDay = calPerDay; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    
    // ... other constructors, helpers, validations ...
}

