package com.lap.solo.entity.employee;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.lap.solo.entity.Account;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Table(name = "attendance")
public class Attendance {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private LocalDateTime checkInTime;
	
	private LocalDateTime checkOutTime;
	
	@NotEmpty
	@Column(columnDefinition="VARCHAR(255) DEFAULT 'Absent'")
	private String status;
	
	private int totalWorkHours;
	
	private int totalWorkMinutes;
	
	private int overTimeHours;
	
	private int overTimeMinutes;
	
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
