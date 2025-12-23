


package examly.service;

import examly.entity.Equipment;
import examly.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List; 

public class EquipmentDAOImpl implements EquipmentDAO {

    @Override
    public boolean addEquipment(Equipment eq) {
        String sql = "INSERT INTO equipment (name, type, quantity, status) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, eq.getName());
            ps.setString(2, eq.getType());
            ps.setInt(3, eq.getQuantity());
            ps.setString(4, eq.getStatus());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Equipment> getAllEquipment() {
        List<Equipment> list = new ArrayList<>();
        String sql = "SELECT * FROM equipment";

        try (Connection conn = DBConnectionUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()) {
                Equipment e = new Equipment(
                    rs.getInt("equipmentId"),
                    rs.getString("name"),
                    rs.getString("type"),
                    rs.getInt("quantity"),
                    rs.getString("status")
                );
                list.add(e);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Equipment getEquipmentById(int equipmentId) {
        String sql = "SELECT * FROM equipment WHERE equipmentId = ?";
        Equipment eq = null;

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, equipmentId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                eq = new Equipment(
                    rs.getInt("equipmentId"),
                    rs.getString("name"),
                    rs.getString("type"),
                    rs.getInt("quantity"),
                    rs.getString("status")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return eq;
    }

    @Override
    public boolean updateEquipment(Equipment eq) {
        String sql = "UPDATE equipment SET name=?, type=?, quantity=?, status=? WHERE equipmentId=?";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, eq.getName());
            ps.setString(2, eq.getType());
            ps.setInt(3, eq.getQuantity());
            ps.setString(4, eq.getStatus());
            ps.setInt(5, eq.getEquipmentId());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean deleteEquipment(int equipmentId) {
        String sql = "DELETE FROM equipment WHERE equipmentId = ?";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, equipmentId);

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
