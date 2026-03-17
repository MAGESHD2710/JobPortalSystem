package com.jobportal.model;

public class Application {

    private int appId;
    private int userId;
    private int jobId;
    private String status;

    public Application(){}

    public Application(int userId,int jobId,String status){
        this.userId=userId;
        this.jobId=jobId;
        this.status=status;
    }

    public int getUserId(){ return userId; }
    public int getJobId(){ return jobId; }
    public String getStatus(){ return status; }
}