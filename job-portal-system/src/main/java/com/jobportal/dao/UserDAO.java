package com.jobportal.dao;

import java.sql.*;
import com.jobportal.model.User;

public class UserDAO {

    public void registerUser(User user){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(name,email,password,role,skills) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,user.getName());
            ps.setString(2,user.getEmail());
            ps.setString(3,user.getPassword());
            ps.setString(4,user.getRole());
            ps.setString(5,user.getSkills());

            ps.executeUpdate();

            System.out.println("User Registered");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

}