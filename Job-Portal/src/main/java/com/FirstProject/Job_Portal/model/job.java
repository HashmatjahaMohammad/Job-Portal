package com.FirstProject.Job_Portal.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "jobs")
public class job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String company;
    private String location;

    @Column(length = 2000)
    private String description;

    private String salary;
    private String type; // FULL_TIME, PART_TIME, INTERNSHIP

    private LocalDate postedDate;
}