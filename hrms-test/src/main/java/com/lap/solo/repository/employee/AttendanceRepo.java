package com.lap.solo.repository.employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.Attendance;

public interface AttendanceRepo extends JpaRepository<Attendance, Long>{

	List<Attendance> findByAccount(Account account);

}
