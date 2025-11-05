package com.lap.solo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.repository.AccountRepository;
import com.lap.solo.repository.employee.DepartmentRepo;

@Service
public class DepartmentService {

	private final AccountRepository accountRepo;
	private final DepartmentRepo departmentRepo;

	public DepartmentService(AccountRepository accountRepo, DepartmentRepo departmentRepo) {
		super();
		this.accountRepo = accountRepo;
		this.departmentRepo = departmentRepo;
	}

	public void save(Department department) {
		departmentRepo.save(department);
	}
	
	public Optional<Department> findById(Long id) {
		return departmentRepo.findById(id);
	}
	
	public Department findDepById(Long id) {
		return departmentRepo.findDepById(id);
	}

	public List<Department> findAll() {
		return departmentRepo.findAll();
	}

	public void updateAccountId(Department department, List<Account> selectedAccounts) {
		selectedAccounts.stream().peek(account -> account.setDepartment(department))
			.forEach(accountRepo::save);
	}
	
	public List<Department> findAllDepartmentsByKeyword(String keyword){
		return departmentRepo.findAllDepartmentsByKeyword(keyword);
	}

	public List<Department> findAll(List<Long> departmentIds) {
		return departmentRepo.findAllById(departmentIds);
	}
	
	public void deleteDepartments(List<Department> departments) {
	    for (Department department : departments) {
	        List<Account> accounts = department.getAccounts();

	        for (Account account : accounts) {
	            account.setDepartment(null);
	        }
	    }

	    departmentRepo.deleteAll(departments);
	}

	public Department findByName(String departmentName) {
		return departmentRepo.findByName(departmentName);
	}

}
