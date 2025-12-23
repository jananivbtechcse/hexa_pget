
package examly.service;

import examly.entity.WorkoutPlan;
import java.util.List;

public interface WorkoutPlanDAO{

    boolean addWorkoutPlan(WorkoutPlan wp);
    List<WorkoutPlan> getPlansByMember(int mid);
    List<WorkoutPlan> getPlansByTrainer(int tid);
    boolean deleteWorkoutPlan(int planId);
}