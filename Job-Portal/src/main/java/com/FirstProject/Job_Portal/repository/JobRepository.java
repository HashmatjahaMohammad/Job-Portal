package com.FirstProject.Job_Portal.repository;

import com.FirstProject.Job_Portal.model.job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<job, Long> {
}