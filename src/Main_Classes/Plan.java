package Main_Classes;

// Package: meal_planner.model
public class Plan {
    private int id;
    private String planName;
    private int duration;
    private int price;
    private int plan_category_id; // FK to Plan Category
    
    // Relationship field
    // private List<Meal> meals; // M-N Relationship via Plan Meals table
    
    // Getters and Setters...
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getPlanName() {
        return planName;
    }
    public void setPlanName(String planName) {
        this.planName = planName;
    }
    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public int getPlan_category_id() {
        return plan_category_id;
    }
    public void setPlan_category_id(int plan_category_id) {
        this.plan_category_id = plan_category_id;
    }
}