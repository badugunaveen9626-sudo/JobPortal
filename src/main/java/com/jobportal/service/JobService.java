package com.jobportal.service;

import java.util.List;

import com.jobportal.entity.Job;

public interface JobService {
	Job createJob(Job job);

	List<Job> getAllJobs();

	List<Job> getJobsByEmployer(Long employerId);
}
