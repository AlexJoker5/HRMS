package com.lap.solo.entity.employee;

import java.time.LocalDate;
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
@Table(name = "contractInfo")
public class ContractInfo {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotEmpty(message = "Please Enter Contract Type")
	private String contractType;
	
	@NotEmpty(message = "Please Enter Start Date")
	private String hiredDate;
	
	@NotEmpty(message = "Please Enter Expired Date")
	private String terminatedDate;
	
	@NotEmpty(message = "Please Enter Working Type")
	private String workingType;
	
	@NotEmpty(message = "Please Enter Contract Duration")
	private String contractDurationType;
	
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
