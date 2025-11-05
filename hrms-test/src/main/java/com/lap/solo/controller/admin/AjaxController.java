package com.lap.solo.controller.admin;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.Attendance;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.entity.employee.JobProfileInfo;
import com.lap.solo.service.AttendanceService;
import com.lap.solo.service.DepartmentService;
import com.lap.solo.service.HrmsUserDetailsService;
import com.lap.solo.service.JobProfileService;
import com.lap.solo.service.api.ServiceResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
public class AjaxController {

	private final HrmsUserDetailsService detailsService;
	private final DepartmentService depService;
	private final AttendanceService attService;
	private final Gson gson;

	public AjaxController(DepartmentService depService, HrmsUserDetailsService detailsService, Gson gson,
			AttendanceService attService) {
		super();
		this.detailsService = detailsService;
		this.depService = depService;
		this.gson = gson;
		this.attService = attService;
	}

	@GetMapping("/admin/api/searchAccounts")
	public ResponseEntity<Object> getAllAccounts(@RequestParam("searchText") String searchText,
			@RequestParam(value = "accountIds") String accountIds) {
		List<Account> accounts = detailsService.searchByFullNameContainsKeyword(searchText);
		System.out.println("Account Ids : " + accountIds);
		if (accountIds != null && !accountIds.isEmpty()) {
			List<Double> doubleIds = gson.fromJson(accountIds, List.class);
			if (doubleIds != null) {
				List<Long> ids = doubleIds.stream().map(Double::longValue).collect(Collectors.toList());
				List<Account> selectedAccounts = detailsService.findAllAccount(ids);
				if (selectedAccounts != null) {
					accounts = detailsService.searchByFullNameContainsKeyword(searchText, selectedAccounts);
				}
			}
		}

		ServiceResponse<List<Account>> response = new ServiceResponse<>("success", accounts);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}

	@GetMapping("/admin/api/saveAccount")
	public ResponseEntity<Object> saveAccount(@RequestParam("accountId") String accountIds) {
		List<Account> selectedAccounts = new ArrayList<>();
		if (accountIds != null && !accountIds.isEmpty()) {
			String[] accountIdStrings = accountIds.split(",");
			List<Long> ids = new ArrayList<>();

			for (String id : accountIdStrings) {
				ids.add(Long.parseLong(id));
			}
			selectedAccounts = detailsService.findAllAccount(ids);
		}
		ServiceResponse<List<Account>> response = new ServiceResponse<>("success", selectedAccounts);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}
	
	@PostMapping("/admin/api/createDepartment")
	public ResponseEntity<Object> addNewDepartment(@RequestParam("accountIds") String accountIds,
			@RequestParam("departmentName") String departmentName, @RequestParam("headOfDepartment") String headOfDepartment, 
			@RequestParam("assignedProjects") String assignedProjects) {
		//Department
		System.out.println("Add Department");
		List<Account> selectedAccounts = new ArrayList<>();
		if (accountIds != null && !accountIds.isEmpty()) {
			List<Double> doubleIds = gson.fromJson(accountIds, List.class);
			if (doubleIds != null) {
				List<Long> ids = doubleIds.stream().map(Double::longValue).collect(Collectors.toList());
				selectedAccounts = detailsService.findAllAccount(ids);
			}
		}
		
		String dName = gson.fromJson(departmentName, String.class);
		String departmentHead = gson.fromJson(headOfDepartment, String.class);
		int projectAssigned = gson.fromJson(assignedProjects, Integer.class);
		
		Department department = new Department();
		department.setDepartmentName(dName);
		department.setHeadOfDepartment(departmentHead);
		department.setAssignedProjects(projectAssigned);
		department.setTotalEmployees(selectedAccounts.size());
		
		depService.save(department);
		depService.updateAccountId(department,selectedAccounts);
		System.out.println("Department : " + department);
		
		ServiceResponse<Department> response = new ServiceResponse<>("success", department);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}
	
	@PutMapping("/admin/api/updateDepartment")
	public ResponseEntity<Object> updateDepartment(@RequestParam("accountIds") String accountIds,
			@RequestParam("departmentName") String departmentName, @RequestParam("headOfDepartment") String headOfDepartment, 
			@RequestParam("assignedProjects") String assignedProjects, @RequestParam("departmentId") String id) {
		//Department
		System.out.println("Edit Department");
		List<Account> selectedAccounts = new ArrayList<>();
		if (accountIds != null && !accountIds.isEmpty()) {
			List<Double> doubleIds = gson.fromJson(accountIds, List.class);
			if (doubleIds != null) {
				List<Long> ids = doubleIds.stream().map(Double::longValue).collect(Collectors.toList());
				selectedAccounts = detailsService.findAllAccount(ids);
			}
		}
		
		String dName = gson.fromJson(departmentName, String.class);
		long departmentId = gson.fromJson(id, Long.class);
		String departmentHead = gson.fromJson(headOfDepartment, String.class);
		int projectAssigned = gson.fromJson(assignedProjects, Integer.class);
		
		Department department = depService.findDepById(departmentId);
		System.out.println("Department in Edit : " + department);
		
		department.setDepartmentName(dName);
		department.setHeadOfDepartment(departmentHead);
		department.setAssignedProjects(projectAssigned);
		department.setTotalEmployees(selectedAccounts.size());
		
		depService.save(department);
		depService.updateAccountId(department,selectedAccounts);
		
		ServiceResponse<Department> response = new ServiceResponse<>("success", department);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}
	
	@GetMapping("/admin/api/searchDepartments")
	public ResponseEntity<Object> getDepartments(@RequestParam("keyword") String keyword) {
		List<Department> departments = depService.findAllDepartmentsByKeyword(keyword);
		ServiceResponse<List<Department>> response = new ServiceResponse<>("success", departments);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}
	
	@DeleteMapping("/admin/api/deleteAccounts")
	public ResponseEntity<Object> deleteAccounts(@RequestParam("checkBoxes") String checkBoxes) {
		List<String> idParam = gson.fromJson(checkBoxes, List.class);
		List<Long> accountIds = idParam.stream().map(param->Long.parseLong(param)).collect(Collectors.toList());
		
		List<Account> deletedAccounts = detailsService.findAllAccount(accountIds);
		System.out.println("ACCOUNTS : " + deletedAccounts);
		detailsService.deleteAccounts(deletedAccounts);
		
		ServiceResponse<List<Account>> response = new ServiceResponse<>("success", deletedAccounts);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}
	
	@DeleteMapping("/admin/api/deleteDepartments")
	public ResponseEntity<Object> deleteDepartment(@RequestParam("checkBoxes") String checkBoxes) {
		List<String> idParam = gson.fromJson(checkBoxes, List.class);
		List<Long> departmentIds = idParam.stream().map(param->Long.parseLong(param)).collect(Collectors.toList());
		
		List<Department> deletedDepartments = depService.findAll(departmentIds);
		System.out.println("ACCOUNTS : " + deletedDepartments);
		depService.deleteDepartments(deletedDepartments);
		
		ServiceResponse<List<Department>> response = new ServiceResponse<>("success", deletedDepartments);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}
	
	@PostMapping("/api/checkInTime")
	public ResponseEntity<Object> addAttendance(@RequestParam("id") String id, @RequestParam("dateTime") String dateTime) {
		
		Long accountId = gson.fromJson(id, Long.class);
		Account account = detailsService.findAccountByID(accountId);
		String checkedInTime = gson.fromJson(dateTime, String.class);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime attendanceDateTime = LocalDateTime.parse(checkedInTime, formatter);
		
		//System.out.println("attendance : " + attendanceDateTime);
		LocalDate currentDate = LocalDate.now();
		List<Attendance> existedAttendances = attService.findByAccount(account);
		Attendance attendance;
		
		System.out.println("Existed Attendances : " + existedAttendances);

		List<Attendance> todayAttendances = existedAttendances.stream()
		        .filter(a -> a.getCreatedOn().toLocalDate().equals(currentDate))
		        .collect(Collectors.toList());
		System.out.println("Today Attendances : " + todayAttendances);
		System.out.println("Today Attendance is Present : " + todayAttendances.isEmpty());
		try {
			attendance = todayAttendances.get(0);
			System.out.println("Today Attendance Date: " + attendance.getCheckInTime());
		} catch (IndexOutOfBoundsException e) {
			attendance = new Attendance();
		}
	    attendance.setCheckInTime(attendanceDateTime);
	    attendance.setStatus("Check In");
	    attendance.setAccount(account);
	    attService.save(attendance);
		ServiceResponse<Attendance> response = new ServiceResponse<>("success", attendance);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}
	
	@PostMapping("/api/checkOutTime")
	public ResponseEntity<Object> updateAttendance(@RequestParam("id") long id, @RequestParam("dateTime") String dateTime) {
		
		Account account = detailsService.findAccountByID(id);
		String checkedOutTime = gson.fromJson(dateTime, String.class);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime checkOutDateTime = LocalDateTime.parse(checkedOutTime, formatter);
		
		//System.out.println("attendance : " + attendanceDateTime);
		LocalDate currentDate = LocalDate.now();
		List<Attendance> attendances = attService.findByAccount(account);
		List<Attendance> attendance = attendances.stream()
				.filter(a -> a.getCheckInTime() != null && a.getCheckInTime().toLocalDate().equals(currentDate))
				.collect(Collectors.toList());
		LocalDateTime checkInDateTime = attendance.get(0).getCheckInTime();
		attendance.get(0).setCheckOutTime(checkOutDateTime);
		
		attendance.get(0).setStatus("Check Out");
		
		Duration duration = Duration.between(checkInDateTime, checkOutDateTime);
		int totalMinutes = duration.toMinutesPart();
		int totalWorkHours = totalMinutes/60;
		int totalWorkMinutes = totalMinutes%60;
		attendance.get(0).setTotalWorkHours(totalWorkHours);
		attendance.get(0).setTotalWorkMinutes(totalWorkMinutes);
		
		if(totalWorkHours>8) {
			int overTime = totalMinutes - (8 *60);
			int overTimeHours = overTime / 60;
			int overTimeMinutes = overTime %60;
			attendance.get(0).setOverTimeHours(overTimeHours);
			attendance.get(0).setOverTimeMinutes(overTime);
		}
        try {
        	attService.save(attendance.get(0));
		} catch (Exception e) {
			System.out.println("Exception  : " + e);
		}
		
		ServiceResponse<Attendance> response = new ServiceResponse<>("success", attendance.get(0));
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}

}
