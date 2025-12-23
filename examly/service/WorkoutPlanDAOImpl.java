package examly.service;

import examly.entity.WorkoutPlan;
import examly.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkoutPlanDAOImpl implements WorkoutPlanDAO {

    @Override
    public boolean addWorkoutPlan(WorkoutPlan wp) {
        String sql = "INSERT INTO workout_plans(member_id, trainer_id, plan_name, duration) VALUES(?,?,?,?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, wp.getMemberId());
            ps.setInt(2, wp.getTrainerId());
            ps.setString(3, wp.getplanName());
            ps.setInt(4, wp.getDuration());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add plan error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteWorkoutPlan(int planId) {
        String sql = "DELETE FROM workout_plans WHERE plan_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, planId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Delete plan error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<WorkoutPlan> getPlansByMember(int mid) {
        List<WorkoutPlan> list = new ArrayList<>();
        String sql = "SELECT * FROM workout_plans WHERE member_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, mid);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new WorkoutPlan(
                        rs.getInt("plan_id"),
                        rs.getInt("member_id"),
                        rs.getInt("trainer_id"),
                        rs.getString("plan_name"),
                        rs.getInt("duration")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Fetch error: " + e.getMessage());
        }

        return list;
    }

    @Override
    public List<WorkoutPlan> getPlansByTrainer(int tid) {
        List<WorkoutPlan> list = new ArrayList<>();
        String sql = "SELECT * FROM workout_plans WHERE trainer_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, tid);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new WorkoutPlan(
                        rs.getInt("plan_id"),
                        rs.getInt("member_id"),
                        rs.getInt("trainer_id"),
                        rs.getString("plan_name"),
                        rs.getInt("duration")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Fetch error: " + e.getMessage());
        }

        return list;
    }
}
