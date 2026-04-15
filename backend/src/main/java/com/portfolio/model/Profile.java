package com.portfolio.model;

import java.util.List;

public class Profile {
    private String name;
    private String title;
    private String email;
    private String phone;
    private String summary;
    private List<String> highlights;

    public Profile(String name, String title, String email, String phone, String summary, List<String> highlights) {
        this.name = name;
        this.title = title;
        this.email = email;
        this.phone = phone;
        this.summary = summary;
        this.highlights = highlights;
    }

    public String getName() { return name; }
    public String getTitle() { return title; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getSummary() { return summary; }
    public List<String> getHighlights() { return highlights; }
}
