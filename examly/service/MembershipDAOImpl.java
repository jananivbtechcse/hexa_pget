package examly.service;

import examly.entity.Member;
import examly.entity.Membership;
import examly.util.DBConnectionUtil;

import java.sql.*;
import java.time.LocalDate;   
import java.util.ArrayList;
import java.util.List;

public class MembershipDAOImpl implements MembershipDAO {

    @Override
    public boolean addMembership(Membership m) {
        String sql = "INSERT INTO memberships (member_id, trainer_id, plan_id, start_date, end_date) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, m.getMemberId());
            ps.setInt(2, m.getTrainerId());
            ps.setInt(3, m.getPlanId());
            ps.setDate(4, m.getStartDate());
            ps.setDate(5, m.getEndDate());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Membership> getAllMemberships() {
        List<Membership> list = new ArrayList<>();
        String sql = "SELECT * FROM memberships";

        try (Connection conn = DBConnectionUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Membership m = new Membership(
                        rs.getInt("membership_id"),
                        rs.getInt("member_id"),
                        rs.getInt("trainer_id"),
                        rs.getInt("plan_id"),
                        rs.getDate("start_date"),
                        rs.getDate("end_date")
                );

                // Status
                LocalDate today = LocalDate.now();
                LocalDate end = m.getEndDate().toLocalDate();

                String status = today.isAfter(end) ? "EXPIRED" : "ACTIVE";
                m.setStatus(status);

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Member> getActiveMembers() {
        List<Member> list = new ArrayList<>();

        String sql = "SELECT m.* FROM members m " +
                "JOIN memberships ms ON m.id = ms.member_id " +
                "WHERE CURDATE() BETWEEN ms.start_date AND ms.end_date";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Member mem = new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("membershipType"),
                        rs.getInt("trainer_id")
                );

                list.add(mem);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Member> getExpiredMembers() {
        List<Member> list = new ArrayList<>();

        String sql = "SELECT m.* FROM members m " +
                "JOIN memberships ms ON m.id = ms.member_id " +
                "WHERE ms.end_date < CURDATE()";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Member mem = new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("membershipType"),
                        rs.getInt("trainer_id")
                );

                list.add(mem);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
