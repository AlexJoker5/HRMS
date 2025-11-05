package com.lap.solo.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.lap.solo.entity.employee.Attendance;
import com.lap.solo.entity.employee.ContractInfo;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.entity.employee.PrivateInfo;
import com.lap.solo.service.localDateTime.LocalDateTimeDeserializer;
import com.lap.solo.service.localDateTime.LocalDateTimeSerializer;
import com.lap.solo.entity.employee.JobProfileInfo;
import com.lap.solo.entity.employee.LeaveRequest;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "account")
public class Account implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotEmpty(message = "Please Enter Your First Name")
	private String firstName;

	@NotEmpty(message = "Please Enter Your Last Name")
	private String lastName;

	@Column(nullable = false, unique = true)
	private String email;

	@NotEmpty(message = "Please Enter Your Password")
	@Column(columnDefinition="VARCHAR(255) DEFAULT '$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'")
	private String password;
	
	@Column(columnDefinition = "decimal(5,1) default 2.0")
    private double leaveBalance;

	private Role role;
	
	@Column(columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private LocalDateTime createdOn;

	@Column(columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private LocalDateTime updatedOn;

	public enum Role {
		EMPLOYEE, HR, ADMIN
	}
	
	public Account() {
		super();
	}
	
	@OneToOne(mappedBy = "account")
	@JsonIgnore
	private PrivateInfo privateInfo;
	 
	@OneToOne(mappedBy = "account")
	private JobProfileInfo jobProfileInfo;
	
	@OneToOne(mappedBy = "account")
	@JsonIgnore
	private ContractInfo contractInfo;
	
	@OneToMany(mappedBy = "account", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Attendance> attendance = new ArrayList<>();
	
	@OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<LeaveRequest> leaveRequest = new ArrayList<>();
	
	@ManyToOne
    @JoinColumn(name = "department_id")
	@JsonIgnore
    private Department department;
	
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
    
    public String getFullname() {
    	return this.firstName + ' ' + this.lastName;
    }

}
