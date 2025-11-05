package com.lap.solo.repository.employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.lap.solo.entity.employee.Department;

public interface DepartmentRepo extends JpaRepository<Department, Long> {
	@Query("SELECT d FROM Department d WHERE d.departmentName LIKE %:keyword%")
	List<Department> findAllDepartmentsByKeyword(String keyword);

	@Query("SELECT d FROM Department d WHERE d.departmentName = :departmentName")
	Department findByName(String departmentName);
	
	Department findDepById(long id);
}
