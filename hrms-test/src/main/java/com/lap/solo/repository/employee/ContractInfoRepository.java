package com.lap.solo.repository.employee;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lap.solo.entity.employee.ContractInfo;

public interface ContractInfoRepository extends JpaRepository<ContractInfo, Long>{

	ContractInfo findByAccountId(Long accountId);
}
