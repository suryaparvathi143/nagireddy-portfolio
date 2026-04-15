package com.portfolio.model;

import java.util.List;

public class Project {
    private String name;
    private String client;
    private String duration;
    private String description;
    private List<String> technologies;
    private List<String> responsibilities;

    public Project(String name, String client, String duration, String description,
                   List<String> technologies, List<String> responsibilities) {
        this.name = name;
        this.client = client;
        this.duration = duration;
        this.description = description;
        this.technologies = technologies;
        this.responsibilities = responsibilities;
    }

    public String getName() { return name; }
    public String getClient() { return client; }
    public String getDuration() { return duration; }
    public String getDescription() { return description; }
    public List<String> getTechnologies() { return technologies; }
    public List<String> getResponsibilities() { return responsibilities; }
}
