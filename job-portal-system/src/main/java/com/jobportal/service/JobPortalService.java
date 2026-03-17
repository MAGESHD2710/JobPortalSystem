package com.jobportal.service;

import java.sql.*;
import com.jobportal.dao.DBConnection;

public class JobPortalService {

    public void suggestJobs(String userSkills){

        try{

            Connection con = DBConnection.getConnection();

            String sql="SELECT * FROM jobs";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("Recommended Jobs:");

            while(rs.next()){

                String requiredSkills = rs.getString("required_skills");

                if(userSkills.toLowerCase().contains(requiredSkills.toLowerCase())){

                    System.out.println(
                        rs.getInt("job_id")+" "+
                        rs.getString("title")+" "+
                        rs.getString("company")+" "+
                        rs.getString("location")
                    );

                }

            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}