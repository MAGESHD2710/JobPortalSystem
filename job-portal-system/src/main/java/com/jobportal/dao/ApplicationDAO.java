package com.jobportal.dao;

import java.sql.*;
import com.jobportal.model.Application;

public class ApplicationDAO {

    public void applyJob(Application app){

        try{

            Connection con = DBConnection.getConnection();

            String sql="INSERT INTO applications(user_id,job_id,status) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,app.getUserId());
            ps.setInt(2,app.getJobId());
            ps.setString(3,app.getStatus());

            ps.executeUpdate();

            System.out.println("Application Submitted");

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}