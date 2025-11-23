package Main_Classes;

public class Meal {
    private int mealId;
    private String mealName;
    private String description;
    private Nutrition nutrition;

    public Meal() {}

    public Meal(int mealId, String mealName, String description, Nutrition nutrition) {
        this.mealId = mealId;
        this.mealName = mealName;
        this.description = description;
        this.nutrition = nutrition;
    }

    public int getMealId() {
        return mealId;
    }

    public void setMealId(int mealId) {
        this.mealId = mealId;
    }

    public String getMealName() {
        return mealName;
    }

    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Nutrition getNutrition() {
        return nutrition;
    }

    public void setNutrition(Nutrition nutrition) {
        this.nutrition = nutrition;
    }
}
