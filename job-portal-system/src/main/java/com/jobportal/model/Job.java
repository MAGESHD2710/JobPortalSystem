package com.jobportal.model;

public class Job {

    private int jobId;
    private String title;
    private String company;
    private String requiredSkills;
    private String location;

    public Job(){}

    public Job(String title,String company,String requiredSkills,String location){
        this.title=title;
        this.company=company;
        this.requiredSkills=requiredSkills;
        this.location=location;
    }

    public int getJobId(){ return jobId; }
    public String getTitle(){ return title; }
    public String getCompany(){ return company; }
    public String getRequiredSkills(){ return requiredSkills; }
    public String getLocation(){ return location; }

    public void setJobId(int jobId){ this.jobId=jobId; }
}