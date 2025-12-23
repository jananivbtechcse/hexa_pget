package examly.service;
import examly.entity.Trainer;
import examly.util.DBConnectionUtil;

import java.sql.*;
import java.util.*;
public class TrainerDAOImpl implements TrainerDAO{
    public boolean addTrainer(Trainer t){
       String sql = "insert into trainers(id,name,exp) value(?,?,?)";
       try(Connection con = DBConnectionUtil.getConnection();
       PreparedStatement ps = con.prepareStatement(sql)){
          ps.setInt(1,t.getId());
          ps.setString(2,t.getName());
          ps.setInt(3,t.getExp());
          return ps.executeUpdate() >0;
       }
       catch(Exception e)
       {
        System.out.println("Add trainer error"+e.getMessage());
        return false;
       }
    }

}