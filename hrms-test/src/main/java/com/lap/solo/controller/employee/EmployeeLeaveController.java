package com.lap.solo.controller.employee;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.LeaveRequest;
import com.lap.solo.service.HrmsUserDetailsService;
import com.lap.solo.service.LeaveRequestService;


@Controller
public class EmployeeLeaveController {
	
	private final HrmsUserDetailsService detailsService;
	private final LeaveRequestService leaveService;
	
	public EmployeeLeaveController(HrmsUserDetailsService detailsService, LeaveRequestService leaveService) {
		super();
		this.detailsService = detailsService;
		this.leaveService = leaveService;
	}
	
	@GetMapping("/em/leave-requests")
	public String index(@Param("keyword") String keyword, Model model, Authentication auth) {
		return findPaginated(1, keyword, model, auth);
	}

	@GetMapping("/em/create-leaveRequest")
	public String createLeaveRequest(Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth", authAccount);
		model.addAttribute("leaveRequest",new LeaveRequest());
		model.addAttribute("pageTitle", "Leave Request Form");
		
		return "/em/leave-form";
	}
	
	
	@PostMapping("/em/create-leaveRequest")
	public String requestLeave(@ModelAttribute LeaveRequest leaveRequest,Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		leaveRequest.setAccount(authAccount);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate startDate = LocalDate.parse(leaveRequest.getStartDate(), formatter);
		LocalDate endDate = LocalDate.parse(leaveRequest.getEndDate(), formatter);
		
		long totalDays = ChronoUnit.DAYS.between(startDate, endDate) + 1;
		
		for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
		    DayOfWeek dayOfWeek = date.getDayOfWeek();
		    if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
		        totalDays--; 
		    }
		}
		if(leaveRequest.getPartialDayHours() != 0) {
			totalDays = 0;
		}
		
		leaveRequest.setStatus("Pending");
		leaveRequest.setTotalDays(totalDays);
		
		leaveService.save(leaveRequest);
		return "redirect:/leave-requests";
	}
	
	@GetMapping("/em/leave-request-form")
	public String showLeaveRequestForm(@Param("id") long id, Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		LeaveRequest leaveRequest = leaveService.findById(id);
		Account account = detailsService.findAccountByID(leaveRequest.getApprovedUserId());

		model.addAttribute("account", account);
		model.addAttribute("leaveRequest", leaveRequest);
		model.addAttribute("auth", authAccount);
		model.addAttribute("pageTitle", "Leave Requests Form");
		return "/em/leave-request-form";
	}
	
	@GetMapping("/em/leave-requests/{pageNo}")
	public String findPaginated(@PathVariable("pageNo") int pageNo, @Param("keyword") String keyword, Model model,
			Authentication auth) {
		int pageSize = 5;
		Page<LeaveRequest> page;
		Account authAccount = detailsService.findAccountByEmail(auth.getName());

		page = leaveService.findPaginated(pageNo, pageSize, keyword, authAccount.getId());

		List<LeaveRequest> leaveRequests = page.getContent();
		System.out.println("Leave Requests : " + leaveRequests);

		model.addAttribute("auth", authAccount);
		model.addAttribute("leaveRequests",leaveRequests);
		model.addAttribute("pageTitle", "LeaveRequests");
		
		model.addAttribute("currentPage", pageNo);
		model.addAttribute("totalPages", page.getTotalPages());
		model.addAttribute("totalItems", page.getTotalElements());
		model.addAttribute("keyword", keyword);
		
		return "/em/leave-requests";

	}

}
