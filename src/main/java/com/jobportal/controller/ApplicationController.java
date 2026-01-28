package com.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.entity.Application;
import com.jobportal.service.ApplicationService;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

	@Autowired
	private ApplicationService applicationService;

	// Candidate applies for a job
	@PostMapping("/apply")
	public ResponseEntity<Application> applyForJob(@RequestBody Application application) {
		Application savedApplication = applicationService.applyForJob(application);
		return ResponseEntity.ok(savedApplication);
	}

	// Get applications by candidate
	@GetMapping("/candidate/{candidateId}")
	public ResponseEntity<List<Application>> getApplicationsByCandidate(@PathVariable Long candidateId) {
		return ResponseEntity.ok(applicationService.getApplicationsByCandidate(candidateId));
	}

	// Get applications by job
	@GetMapping("/job/{jobId}")
	public ResponseEntity<List<Application>> getApplicationsByJob(@PathVariable Long jobId) {
		return ResponseEntity.ok(applicationService.getApplicationsByJob(jobId));
	}

	@PutMapping("/{id}/status")
	public ResponseEntity<Application> updateStatus(@PathVariable Long id, @RequestParam String status) {

		return ResponseEntity.ok(applicationService.updateApplicationStatus(id, status));
	}

}
