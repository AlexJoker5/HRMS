package com.lap.solo.repository.employee;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lap.solo.entity.employee.JobProfileInfo;
import com.lap.solo.entity.employee.PrivateInfo;

public interface JobProfileInfoRepository extends JpaRepository<JobProfileInfo, Long>{

	JobProfileInfo findByAccountId(Long accountId);
}
