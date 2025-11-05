package com.lap.solo.service;

import org.springframework.stereotype.Service;

import com.lap.solo.entity.employee.ContractInfo;
import com.lap.solo.entity.employee.JobProfileInfo;
import com.lap.solo.repository.AccountRepository;
import com.lap.solo.repository.employee.ContractInfoRepository;
import com.lap.solo.repository.employee.DepartmentRepo;
import com.lap.solo.repository.employee.JobProfileInfoRepository;
import com.lap.solo.repository.employee.PrivateInfoRepository;

@Service
public class ContractInfoService {
	
	private final ContractInfoRepository contractRepo;

	public ContractInfoService(ContractInfoRepository contractRepo) {
		super();
		this.contractRepo = contractRepo;
	}
	
	
	public ContractInfo findByAccountId(Long id) {
		return contractRepo.findByAccountId(id);
	}

}
