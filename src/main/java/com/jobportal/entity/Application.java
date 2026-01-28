package com.jobportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Application {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "candidate_id", nullable = false)
	private User candidate;

	@ManyToOne
	@JoinColumn(name = "job_id", nullable = false)
	private Job job;

	// APPLIED / ACCEPTED / REJECTED
	@Column(nullable = false)
	private String status;

	@PrePersist
	public void setDefaultStatus() {
		if (status == null) {
			status = "APPLIED";
		}
	}
}
