package com.jobportal.dao;

import java.sql.*;
import com.jobportal.model.Job;

public class JobDAO {

    public void postJob(Job job){

        try{

            Connection con = DBConnection.getConnection();

            String sql="INSERT INTO jobs(title,company,required_skills,location) VALUES(?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,job.getTitle());
            ps.setString(2,job.getCompany());
            ps.setString(3,job.getRequiredSkills());
            ps.setString(4,job.getLocation());

            ps.executeUpdate();

            System.out.println("Job Posted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

}