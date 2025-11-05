package com.lap.solo.repository.employee;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lap.solo.entity.employee.PrivateInfo;

public interface PrivateInfoRepository extends JpaRepository<PrivateInfo, Long>{
	
	PrivateInfo findByAccountId(Long accountId);

}
