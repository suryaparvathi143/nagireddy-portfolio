package com.portfolio.model;

import java.util.List;

public class Experience {
    private String company;
    private String role;
    private String location;
    private String duration;
    private List<String> responsibilities;

    public Experience(String company, String role, String location, String duration, List<String> responsibilities) {
        this.company = company;
        this.role = role;
        this.location = location;
        this.duration = duration;
        this.responsibilities = responsibilities;
    }

    public String getCompany() { return company; }
    public String getRole() { return role; }
    public String getLocation() { return location; }
    public String getDuration() { return duration; }
    public List<String> getResponsibilities() { return responsibilities; }
}
