package com.portfolio.controller;

import com.portfolio.model.Experience;
import com.portfolio.model.Profile;
import com.portfolio.model.Project;
import com.portfolio.model.Skill;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PortfolioController {

    @GetMapping("/profile")
    public Profile getProfile() {
        return new Profile(
            "Avula Nagireddy",
            "Java Full Stack Developer",
            "anreddy7816@gmail.com",
            "+91 9866167816",
            "Experienced Java Full Stack Developer with 9+ years of expertise in software design, development and maintenance of enterprise-grade web applications. Certified AWS Cloud Practitioner with hands-on experience in Microservices architecture, React, Angular, and Spring Boot.",
            List.of(
                "9+ Years of Full Stack Development Experience",
                "AWS Cloud Practitioner Certified",
                "Expert in Spring Boot & Microservices",
                "Proficient in React & Angular",
                "Agile / Scrum Practitioner"
            )
        );
    }

    @GetMapping("/skills")
    public List<Skill> getSkills() {
        return List.of(
            new Skill("Backend", List.of("Java", "Spring Boot", "Spring MVC", "Hibernate", "JPA", "Microservices", "REST APIs", "SOAP Web Services", "JDBC", "Servlets", "JSP")),
            new Skill("Frontend", List.of("React", "Angular", "AngularJS", "HTML5", "CSS3", "JavaScript", "jQuery", "Ajax")),
            new Skill("Databases", List.of("Oracle", "MySQL")),
            new Skill("Cloud & DevOps", List.of("AWS (Certified)", "Jenkins", "PCF", "Bamboo", "Maven", "Git", "Docker")),
            new Skill("Tools & Platforms", List.of("Eclipse", "STS", "JIRA", "Swagger", "Apache Tomcat", "WebSphere", "HP ALM", "ServiceNow"))
        );
    }

    @GetMapping("/experience")
    public List<Experience> getExperience() {
        return List.of(
            new Experience(
                "Concentrix",
                "Lead Consultant",
                "Hyderabad",
                "Apr 2023 – Present",
                List.of(
                    "Working as a Java Full Stack Developer on Union Pacific's CrewPro railroad crew management system",
                    "Attending stand-up calls and translating client requirements into Jira stories from Epics",
                    "Implementing UI pages in React and Backend REST APIs in Spring Boot",
                    "Writing unit test cases for backend using JUnit and Mockito"
                )
            ),
            new Experience(
                "Ness Technologies India Pvt Ltd",
                "Senior Software Engineer",
                "Hyderabad",
                "Sep 2021 – Feb 2023",
                List.of(
                    "Led migration of applications from WAS7 to WAS9 for McLane wholesale supply chain",
                    "Converted front-end pages into Angular from Vaadin & Struts frameworks",
                    "Migrated backend from Struts/Servlets/JSP to Spring Boot microservices",
                    "Scanned and remediated security vulnerabilities; deployed via Jenkins on PCF"
                )
            ),
            new Experience(
                "Mphasis Limited",
                "Senior Software Engineer",
                "Bangalore",
                "Apr 2019 – Aug 2021",
                List.of(
                    "Developed FedEx Ground FXG-MOON logistics scheduling system from scratch",
                    "Built RESTful API endpoints consumed by multiple internal teams",
                    "Integrated with third-party SOAP web services for logistics operations",
                    "Integrated front-end modules with APIs using AngularJS"
                )
            ),
            new Experience(
                "CGI ISMC Pvt Ltd",
                "Software Engineer",
                "Bangalore",
                "Oct 2014 – Mar 2019",
                List.of(
                    "Implemented MVC controller, service and DAO components for Schroders Consert project",
                    "Developed Motor Front End System (MFES) for motor insurance quote and policy issuance",
                    "Integrated with Ifoundry product via web services for pricing and rating",
                    "Participated in requirement discussions, code reviews and bug fixing"
                )
            )
        );
    }

    @GetMapping("/projects")
    public List<Project> getProjects() {
        return List.of(
            new Project(
                "CrewPro Vacation",
                "Union Pacific",
                "Apr 2023 – Present",
                "Union Pacific CrewPro is a railroad crew management and scheduling platform providing real-time crew supply/demand matching, vacation bidding, guarantee payments, and travel accommodation scheduling for rail crew across the US.",
                List.of("Java", "Spring Boot", "JPA", "Oracle", "SOAP", "RESTful Web Services", "React", "HTML", "CSS", "JUnit", "Mockito", "Jenkins", "ICE"),
                List.of(
                    "Full stack development using React (UI) and Spring Boot (backend)",
                    "Created Jira stories from Epics based on client requirements",
                    "Wrote comprehensive unit tests with JUnit and Mockito"
                )
            ),
            new Project(
                "App Migration",
                "McLane",
                "Sep 2021 – Feb 2023",
                "McLane is a leading American wholesale supply chain services company. The project involved migrating all applications from WAS7 to WAS9, fixing security vulnerabilities, converting frontend from Struts/Vaadin to Angular, and restructuring to Maven builds.",
                List.of("Java", "Spring Boot", "Hibernate", "Oracle", "Angular", "HTML", "CSS", "JUnit", "Mockito", "Jenkins", "PCF"),
                List.of(
                    "Created development approach documents for each application",
                    "Scanned and fixed code vulnerabilities; resolved code smells",
                    "Converted frontend from Vaadin & Struts to Angular",
                    "Migrated backend from Struts/Servlets/JSP to Spring Boot"
                )
            ),
            new Project(
                "FXG MOON",
                "FedEx Ground",
                "Apr 2019 – Aug 2021",
                "FXG-MOON is part of the FedEx Ground channel across US and Canada, focused on Linehaul Operations — Sort and Dispatch Scheduling. The team built RESTful endpoints and integrated multiple internal systems for logistics operations.",
                List.of("Java", "Spring Boot", "Hibernate", "Oracle", "SOAP", "RESTful Web Services", "AngularJS", "HTML", "CSS"),
                List.of(
                    "Developed REST API endpoints consumed by multiple internal teams",
                    "Integrated front-end modules with Spring Boot APIs using AngularJS",
                    "Integrated with third-party SOAP web services for facility operations",
                    "Performed full unit testing for all frontend and backend modules"
                )
            ),
            new Project(
                "Consert (MFES)",
                "Schroders",
                "Jan 2016 – Mar 2019",
                "Motor Front End System (MFES) is an MVC application for motor insurance quote issuance and policy management. It integrates with Ifoundry for product details, pricing and rating, and handles scrutiny, approvals and renewals.",
                List.of("Java", "Hibernate", "Spring MVC", "Web Services", "Oracle", "WebSphere", "Eclipse", "HP ALM", "ServiceNow"),
                List.of(
                    "Implemented controller, service, and DAO layers",
                    "Integrated with Ifoundry product via loosely-coupled web services",
                    "Participated in scrum calls and requirement discussions",
                    "Wrote unit and integration test cases with JUnit; handled bug fixes"
                )
            )
        );
    }

    @GetMapping("/education")
    public List<java.util.Map<String, String>> getEducation() {
        return List.of(
            java.util.Map.of(
                "degree", "B.Tech – Electrical & Electronics Engineering",
                "institution", "JNTUK",
                "year", "2013",
                "score", "72.80%"
            )
        );
    }
}
