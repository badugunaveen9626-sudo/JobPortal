package com.jobportal.service;

import java.util.List;

import com.jobportal.entity.Application;

public interface ApplicationService {

	Application applyForJob(Application application);

	List<Application> getApplicationsByCandidate(Long candidateId);

	List<Application> getApplicationsByJob(Long jobId);
	
	 Application updateApplicationStatus(Long applicationId, String status);
}
