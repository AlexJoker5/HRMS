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
@Table(name = "privateInfo")
public class PrivateInfo {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotEmpty(message = "Please Enter Address")
	private String address;
	
	@NotEmpty(message = "Please Enter Phone No")
	private String phoneNo;
	
	@NotEmpty(message = "Please Enter National ID")
	private String nationalId;
	
	@NotEmpty(message = "Please Choose Nationality")
	private String nationality;
	
	@NotEmpty(message = "Please Choose Gender")
	private String gender;
	
	@NotEmpty(message = "Please Choose Date of Birth")
	private String dateOfBirth;
	
	private int age;
	
	@NotEmpty(message = "Please Enter Place of Birth")
	private String placeOfBirth;
	
	@NotEmpty(message = "Please Choose Marital Status")
	private String maritalStatus;
	
	private String numberOfChildren;
	
	@NotEmpty(message = "Please Enter Emergency Contact Name")
	private String emergencyContactName;
	
	@NotEmpty(message = "Please Enter Emergency Contact Phone No")
	private String emergencyContactPhoneNo;
	
	@NotEmpty(message = "Please Choose Certificate Level")
	private String certificateLevel;
	
	private String fieldOfStudy;
	
	@NotEmpty(message = "Please Enter School Name")
	private String schoolName;
	
	@Column(columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private LocalDateTime createdOn;

	@Column(columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private LocalDateTime updatedOn;
	
	@OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "account_id", referencedColumnName = "id")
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
