package com.lap.solo.repository.employee;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.LeaveRequest;

public interface LeaveRequestRepo extends JpaRepository<LeaveRequest, Long>{

	List<LeaveRequest> findAllByStatus(String status);
	
	LeaveRequest findById(long id);

	@Query("SELECT lr FROM LeaveRequest lr JOIN lr.account a WHERE lr.leaveTitle LIKE %:keyword% "
			+ "OR lr.status LIKE %:keyword% "
			+ "OR lr.reasonForLeave LIKE %:keyword% "
			+ "OR CONCAT(a.firstName, ' ', a.lastName) LIKE %:keyword% ")
	Page<LeaveRequest> findAll(String keyword, Pageable pageable);
	
	@Query("SELECT lr FROM LeaveRequest lr JOIN lr.account a WHERE a.id = :accountId "
			+ "AND (lr.leaveTitle LIKE %:keyword% "
			+ "OR lr.status LIKE %:keyword% "
			+ "OR lr.reasonForLeave LIKE %:keyword% "
			+ "OR CONCAT(a.firstName, ' ', a.lastName) LIKE %:keyword% )")
	Page<LeaveRequest> findAll(String keyword, Long accountId, Pageable pageable);

	List<LeaveRequest> findByAccount(Account account);
	
	@Query("SELECT lr FROM LeaveRequest lr JOIN lr.account a WHERE a.id = :accountId ")
	Page<LeaveRequest> findAll(Long accountId, Pageable pageable);


}
