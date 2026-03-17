package com.jobportal.ui;

import java.util.Scanner;

import com.jobportal.dao.*;
import com.jobportal.model.*;
import com.jobportal.service.JobPortalService;

public class MainApp {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        JobDAO jobDAO = new JobDAO();
        ApplicationDAO appDAO = new ApplicationDAO();
        JobPortalService service = new JobPortalService();

        while(true){

            System.out.println("\n===== JOB PORTAL =====");
            System.out.println("1 Register User");
            System.out.println("2 Post Job");
            System.out.println("3 Apply Job");
            System.out.println("4 Skill Based Job Suggestion");
            System.out.println("5 Exit");

            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.println("Name:");
                    String name=sc.nextLine();

                    System.out.println("Email:");
                    String email=sc.nextLine();

                    System.out.println("Password:");
                    String password=sc.nextLine();

                    System.out.println("Role(JobSeeker/Company):");
                    String role=sc.nextLine();

                    System.out.println("Skills:");
                    String skills=sc.nextLine();

                    User user=new User(name,email,password,role,skills);

                    userDAO.registerUser(user);

                    break;

                case 2:

                    System.out.println("Job Title:");
                    String title=sc.nextLine();

                    System.out.println("Company:");
                    String company=sc.nextLine();

                    System.out.println("Required Skills:");
                    String reqSkills=sc.nextLine();

                    System.out.println("Location:");
                    String location=sc.nextLine();

                    Job job=new Job(title,company,reqSkills,location);

                    jobDAO.postJob(job);

                    break;

                case 3:

                    System.out.println("User ID:");
                    int uid=sc.nextInt();

                    System.out.println("Job ID:");
                    int jid=sc.nextInt();

                    Application app=new Application(uid,jid,"Applied");

                    appDAO.applyJob(app);

                    break;

                case 4:

                    System.out.println("Enter Your Skills:");
                    String skill=sc.nextLine();

                    service.suggestJobs(skill);

                    break;

                case 5:

                    System.exit(0);

            }

        }

    }

}