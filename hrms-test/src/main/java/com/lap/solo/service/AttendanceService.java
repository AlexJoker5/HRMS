package com.lap.solo.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.Attendance;
import com.lap.solo.repository.AccountRepository;
import com.lap.solo.repository.employee.AttendanceRepo;

@Service
public class AttendanceService {

	private final AttendanceRepo attRepo;
	private final AccountRepository accountRepo;

	public AttendanceService(AttendanceRepo attRepo, AccountRepository accountRepo) {
		super();
		this.attRepo = attRepo;
		this.accountRepo = accountRepo;
	}

	public List<Attendance> findAll() {
		return attRepo.findAll();
	}

	public void save(Attendance attendance) {
		attRepo.save(attendance);
	}

	public List<Attendance> findByAccount(Account account) {
		return attRepo.findByAccount(account);
	}

	@Scheduled(cron = "0 35 21 * * *")
	public void createAttendanceRecordsForAllEmployees() {
		List<Account> accounts = accountRepo.findAll();

		for (Account account : accounts) {
			LocalDate currentDate = LocalDate.now();
			List<Attendance> existedAttendances = account.getAttendance();
			boolean hasTodayAttendance = existedAttendances.stream()
	                .anyMatch(attendance -> attendance.getCheckInTime() != null && attendance.getCheckInTime().toLocalDate().equals(currentDate));
			//System.out.println("Has Today Attedance : " + hasTodayAttendance);
			if(!hasTodayAttendance) {
				Attendance attendance = new Attendance();
				attendance.setStatus("Offline");
				attendance.setAccount(account);
				save(attendance);
			}
			
		}
	}
	
	@Scheduled(cron = "0 36 21 * * *")
	public void setAbsence() {
		List<Attendance> attendances = attRepo.findAll();
		LocalDateTime startTime = LocalDate.now().atStartOfDay();
		LocalDateTime endTime = LocalDateTime.now();
		System.out.println("SEt Absent");
		System.out.println("Today Attednace list " + attendances);
		
		for(Attendance attendance : attendances) {
			System.out.println("Start Time : " + startTime +" : " + startTime.isBefore(attendance.getCreatedOn()));
			System.out.println("Created On : " + attendance.getCreatedOn());
			System.out.println("End Time : " + endTime + " : " + endTime.isAfter(attendance.getCreatedOn()));
			System.out.println("Status : " + attendance.getStatus() + " : " + attendance.getStatus().equals("Offline"));
			if(attendance.getStatus().equals("Offline") && startTime.isBefore(attendance.getCreatedOn()) && endTime.isAfter(attendance.getCreatedOn())  ) {
				attendance.setStatus("Absent");
				save(attendance);
			}
		}
	}

}
