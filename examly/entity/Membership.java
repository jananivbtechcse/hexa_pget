package examly.entity;

import java.sql.Date;

public class Membership {
    private int membershipId;
    private int memberId;
    private int trainerId;
    private int planId;
    private Date startDate;
    private Date endDate;
    private String status;  // ACTIVE / EXPIRED

    public Membership() {}

    public Membership(int membershipId, int memberId, int trainerId, int planId,
                      Date startDate, Date endDate) {
        this.membershipId = membershipId;
        this.memberId = memberId;
        this.trainerId = trainerId;
        this.planId = planId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters & Setters
    public int getMembershipId() { return membershipId; }
    public void setMembershipId(int membershipId) { this.membershipId = membershipId; }

    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }

    public int getTrainerId() { return trainerId; }
    public void setTrainerId(int trainerId) { this.trainerId = trainerId; }

    public int getPlanId() { return planId; }
    public void setPlanId(int planId) { this.planId = planId; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Membership{" +
                "membershipId=" + membershipId +
                ", memberId=" + memberId +
                ", trainerId=" + trainerId +
                ", planId=" + planId +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", status='" + status + '\'' +
                '}';
    }
}
