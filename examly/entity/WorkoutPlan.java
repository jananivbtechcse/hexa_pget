package examly.entity;

public class WorkoutPlan {
    private int planId;
    private int memberId;
    private int trainerId;
    private String planName;
    private int duration;

    public WorkoutPlan() {}

    public WorkoutPlan(int planId, int memberId, int trainerId, String planName, int duration) {
        this.planId = planId;
        this.memberId = memberId;
        this.trainerId = trainerId;
        this.planName = planName;
        this.duration = duration;
    }

    public WorkoutPlan(int memberId, int trainerId, String planName, int duration) {
        this.memberId = memberId;
        this.trainerId = trainerId;
        this.planName = planName;
        this.duration = duration;
    }

    public int getplanId() { return planId; }
    public void setplanId(int planId) { this.planId = planId; }

    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }

    public int getTrainerId() { return trainerId; }
    public void setTrainerId(int trainerId) { this.trainerId = trainerId; }

    public String getplanName() { return planName; }
    public void setplanName(String planName) { this.planName = planName; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    @Override
     public String toString() {
    return "WorkoutPlan {" +
            "planId=" + planId +
            ", memberId=" + memberId +
            ", trainerId=" + trainerId +
            '}';
}

}
