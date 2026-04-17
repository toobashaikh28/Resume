package com.example.resumeBuilder.model;


public class Experience {
    private String title;
    private String organization;
    private String description;
    
    public Experience() {}
    
    public Experience(String title, String organization, String description) {
        this.title = title;
        this.organization = organization;
        this.description = description;
    }
    
    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}