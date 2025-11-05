package com.lap.solo.entity.employee;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.lap.solo.entity.Account;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "leaveRequest")
public class LeaveRequest {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotEmpty
	private String leaveTitle;
	
	@NotEmpty
	private String leaveType;
	
	private String startDate;
	
	@Column(columnDefinition="VARCHAR(255) DEFAULT 'Pending'")
	private String status;
	
	private String endDate;
	
	private long totalDays;
	
	private int partialDayHours;
	
	@NotEmpty
	private String reasonForLeave;
	
	private String commentByHR;
	
	private Long approvedUserId;
	
	@Column(columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private LocalDateTime createdOn;

	@Column(columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private LocalDateTime updatedOn;
	
	@ManyToOne
    @JoinColumn(name = "account_id")
	@JsonIgnore
    private Account account;
	
	@PrePersist
    public void prePersist() {
        createdOn = LocalDateTime.now();
        updatedOn = LocalDateTime.now();
    }
	
	@PreUpdate
    public void preUpdate() {
		createdOn = getCreatedOn();
        updatedOn = LocalDateTime.now();
    }

}
