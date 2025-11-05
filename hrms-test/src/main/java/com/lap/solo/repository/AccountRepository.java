package com.lap.solo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.entity.employee.LeaveRequest;

public interface AccountRepository extends JpaRepository<Account, Long>{
	Optional<Account> findByEmail(String email);
	
	Account findAccountByEmail(String email);
	
	@Query("SELECT a FROM Account a WHERE CONCAT(a.firstName, ' ', a.lastName) LIKE %:keyword%")
    List<Account> findByFullNameContainsKeyword(String keyword);
	
	List<Account> findAllByIdIn(List<Long> id);

	@Query("SELECT a FROM Account a WHERE  CONCAT(a.firstName, ' ', a.lastName) LIKE %:keyword%")
    Page<Account> findAll(String keyword, Pageable pageable);

	List<Account> findByDepartment(Optional<Department> department);
	
}
