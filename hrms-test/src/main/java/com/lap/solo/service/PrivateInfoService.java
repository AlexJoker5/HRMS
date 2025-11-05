package com.lap.solo.service;

import org.springframework.stereotype.Service;

import com.lap.solo.entity.employee.PrivateInfo;
import com.lap.solo.repository.AccountRepository;
import com.lap.solo.repository.employee.ContractInfoRepository;
import com.lap.solo.repository.employee.DepartmentRepo;
import com.lap.solo.repository.employee.JobProfileInfoRepository;
import com.lap.solo.repository.employee.PrivateInfoRepository;

@Service
public class PrivateInfoService {
	
	private final AccountRepository accountRepo;
	private final ContractInfoRepository contractRepo;
	private final PrivateInfoRepository privateRepo;
	private final JobProfileInfoRepository jobRepo;
	private final DepartmentRepo departmentRepo;

	public PrivateInfoService(AccountRepository accountRepo, ContractInfoRepository contractRepo,
			PrivateInfoRepository privateRepo, JobProfileInfoRepository jobRepo, DepartmentRepo departmentRepo) {
		super();
		this.accountRepo = accountRepo;
		this.contractRepo = contractRepo;
		this.privateRepo = privateRepo;
		this.jobRepo = jobRepo;
		this.departmentRepo = departmentRepo;
	}
	
	public PrivateInfo findByAccountId(Long id) {
		return privateRepo.findByAccountId(id);
	}


}
