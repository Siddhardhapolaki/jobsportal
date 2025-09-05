package com.example.jobsportal.controller;

import com.example.jobsportal.dao.AppliedJobDao;
import com.example.jobsportal.model.AppliedJob;
// import com.example.jobsportal.model.Job;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;


@RestController
@RequestMapping("/applied-jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class AppliedJobController {

    private final AppliedJobDao appliedJobDao;

    public AppliedJobController() throws SQLException {
        this.appliedJobDao = new AppliedJobDao();
    }

    @PostMapping("/apply/{userId}/{jobId}")
    public String applyJob(@PathVariable int userId, @PathVariable int jobId) throws SQLException {
        boolean applied = appliedJobDao.applyJob(userId, jobId);
        return applied ? "Job Applied Successfully" : "Failed to Apply";
    }

    @GetMapping("/{userId}")
    public List<AppliedJob> getAppliedJobs(@PathVariable int userId) throws SQLException {
        return appliedJobDao.getAppliedJobsByUser(userId);
    }
}
