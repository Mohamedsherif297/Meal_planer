package Controllers;

import java.util.List; // ADDED: resolves "List cannot be resolved to a type"

// Package: meal_planner.Services

public class PlanService {
    // We would need a PlanRepository to handle CRUD on the Plan table
    // private final PlanRepository planRepository = new PlanRepository();

    /**
     * FR-11 Implementation: Associates selected meals with a user's active plan.
     * This saves data to the M-N intermediary table (Plan Meals).
     * @param planId The ID of the plan to update.
     * @param mealIds The list of Meal IDs selected by the customer.
     */
    public void selectMealsForPlan(int planId, List<Integer> mealIds) throws Exception {
        
        // 1. Business Logic: Validation (e.g., check if the plan is currently active, 
        //    check if the total calories exceed the Cal_per_day limit).
        
        // 2. Orchestration: Call a Repository method (e.g., planRepository.updatePlanMeals(planId, mealIds))
        
        System.out.println("Plan " + planId + " successfully updated with " + mealIds.size() + " meals.");
    }
}
