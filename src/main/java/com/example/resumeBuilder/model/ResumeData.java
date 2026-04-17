package com.example.resumeBuilder.model;

import java.util.ArrayList;
import java.util.List;

public class ResumeData {
    private PersonalInfo personal;
    private String summary;
    private List<Experience> experiences;
    private List<Education> educations;
    private List<String> skills;
    
    public ResumeData() {
        this.personal = new PersonalInfo();
        this.summary = "";
        this.experiences = new ArrayList<>();
        this.educations = new ArrayList<>();
        this.skills = new ArrayList<>();
    }
    
    // Getters and Setters
    public PersonalInfo getPersonal() { return personal; }
    public void setPersonal(PersonalInfo personal) { this.personal = personal; }
    
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    
    public List<Experience> getExperiences() { return experiences; }
    public void setExperiences(List<Experience> experiences) { this.experiences = experiences; }
    
    public List<Education> getEducations() { return educations; }
    public void setEducations(List<Education> educations) { this.educations = educations; }
    
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
}