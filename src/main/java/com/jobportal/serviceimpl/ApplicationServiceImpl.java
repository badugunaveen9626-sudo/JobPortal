package com.jobportal.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.entity.Application;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.service.ApplicationService;

@Service
public class ApplicationServiceImpl implements ApplicationService {

	@Autowired
	private ApplicationRepository applicationRepository;

	@Override
	public Application applyForJob(Application application) {

		// set default status explicitly
		application.setStatus("APPLIED");

		return applicationRepository.save(application);
	}

	@Override
	public List<Application> getApplicationsByCandidate(Long candidateId) {
		return applicationRepository.findByCandidateId(candidateId);
	}

	@Override
	public List<Application> getApplicationsByJob(Long jobId) {
		return applicationRepository.findByJobId(jobId);
	}

	@Override
	public Application updateApplicationStatus(Long applicationId, String status) {
		Application application = applicationRepository.findById(applicationId)
				.orElseThrow(() -> new RuntimeException("Application not found"));

		application.setStatus(status);

		return applicationRepository.save(application);
	}
}
