package com.example.resumeBuilder.model;

public class PersonalInfo {
    private String fullName;
    private String jobTitle;
    private String email;
    private String phone;
    private String location;
    
    public PersonalInfo() {
        this.fullName = "Your Name";
        this.jobTitle = "Professional Title";
        this.email = "email@example.com";
        this.phone = "+1 234 567 890";
        this.location = "City, Country";
    }
    
    // Getters and Setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}