package com.lap.solo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.entity.employee.LeaveRequest;
import com.lap.solo.repository.employee.LeaveRequestRepo;

@Service
public class LeaveRequestService {

	private final LeaveRequestRepo leaveRepo;
	
	public LeaveRequestService(LeaveRequestRepo leaveRepo) {
		super();
		this.leaveRepo = leaveRepo;
	}
	
	public void save(LeaveRequest leaveRequest) {
		leaveRepo.save(leaveRequest);
	}
	
	public void delete(LeaveRequest leaveRequest) {
		leaveRepo.delete(leaveRequest);
	}

	public List<LeaveRequest> findAllByStatus(String status) {
		return leaveRepo.findAllByStatus(status);
	}

	public LeaveRequest findById(long id) {
		return leaveRepo.findById(id);
	}
	
	public List<LeaveRequest> findByAccount(Account account){
		return leaveRepo.findByAccount(account);
	}

	public List<LeaveRequest> findAll() {
		return leaveRepo.findAll();
	}
	
	public Page<LeaveRequest> findPaginated(int pageNo, int pageSize, String keyword){
		Pageable pageable = PageRequest.of(pageNo - 1, pageSize);
		if(keyword != null) return leaveRepo.findAll(keyword,pageable);
		return leaveRepo.findAll(pageable);
	}
	
	public Page<LeaveRequest> findPaginated(int pageNo, int pageSize, String keyword ,Long accountId){
		Pageable pageable = PageRequest.of(pageNo - 1, pageSize);
		if(keyword != null) return leaveRepo.findAll(keyword,accountId,pageable);
		return leaveRepo.findAll(accountId,pageable);
	}
	
}
