package com.example.jobsportal.controller;

import com.example.jobsportal.model.Job;
import com.example.jobsportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @GetMapping
    public List<Job> getAllJobs() {
        List<Job> jobs = new ArrayList<>(jobRepository.findAll()) ;
        System.out.println("jobs:"+jobs.get(0).getTitle());
        return jobs;
    }

  
    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        System.out.println("Deleted");
        jobRepository.deleteById(id);
    }
}

