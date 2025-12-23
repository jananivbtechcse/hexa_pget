package examly.service;

import examly.entity.Member;
import examly.exceptions.MemberAlreadyExistsException;
import examly.entity.Membership;
import examly.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAOImpl implements MemberDAO {

    @Override
    public boolean addMember(Member m) throws MemberAlreadyExistsException {
        String check = "select * from members where id=?";
       String sql = "INSERT INTO members(id, name, age, membershipType,trainer_id) VALUES (?, ?, ?, ?,?)";
       try(Connection con = DBConnectionUtil.getConnection()){
        PreparedStatement checkps = con.prepareStatement(check);
        checkps.setInt(1,m.getId());
        ResultSet rs = checkps.executeQuery();
        if(rs.next()){
            throw new MemberAlreadyExistsException("member already exists");

        }
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, m.getId());
        ps.setString(2, m.getName());
        ps.setInt(3, m.getAge());
        ps.setString(4, m.getMembershipType());
        ps.setInt(5, m.getTrainerId());

        return ps.executeUpdate() >0;
       

        // try (Connection con = DBConnectionUtil.getConnection();
        //      PreparedStatement ps = con.prepareStatement(sql)) {

        //     ps.setInt(1, m.getId());
        //     ps.setString(2, m.getName());
        //     ps.setInt(3, m.getAge());
        //     ps.setString(4, m.getMembershipType());
        //     ps.setInt(5,m.getTrainerId());

        //     return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add Member Error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Member getMemberById(int id) {
        String sql = "SELECT * FROM members WHERE id = ?";
        Member m = null;

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                m = new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("membershipType"),
                        rs.getInt("trainer_id")

                );
            }

        } catch (Exception e) {
            System.out.println("Fetch Error: " + e.getMessage());
        }

        return m;
    }

    @Override
    public List<Member> getAllMembers() {
        List<Member> list = new ArrayList<>();

        String sql = "SELECT * FROM members";

        try (Connection con = DBConnectionUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("membershipType"),
                        rs.getInt("trainer_id")
                ));
            }

        } catch (Exception e) {
            System.out.println("Fetch All Error: " + e.getMessage());
        }

        return list;
    }

    @Override
    public boolean updateMember(Member m) {
        String sql = "UPDATE members SET name=?, age=?, membershipType=?, trainer_id=? WHERE id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setInt(2, m.getAge());
            ps.setString(3, m.getMembershipType());
            ps.setInt(4, m.getTrainerId());
            ps.setInt(5, m.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteMember(int id) {
        String sql = "DELETE FROM members WHERE id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
            return false;
        }
    }


}
