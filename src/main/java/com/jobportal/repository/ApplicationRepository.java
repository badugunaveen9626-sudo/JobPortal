package com.jobportal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobportal.entity.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
	// 🔑 THIS IS THE IMPORTANT ONE
	List<Application> findByCandidateId(Long candidateId);

	List<Application> findByJobId(Long jobId);

	Optional<Application> findById(Long id);

	// Add this for checking if a candidate already applied for a job
	boolean existsByCandidateIdAndJobId(Long candidateId, Long jobId);
}
