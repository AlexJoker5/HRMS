package com.lap.solo.controller.admin;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.entity.employee.LeaveRequest;
import com.lap.solo.service.HrmsUserDetailsService;
import com.lap.solo.service.LeaveRequestService;

@Controller
public class AdminLeaveRequestController {

	private final HrmsUserDetailsService detailsService;
	private final LeaveRequestService leaveService;

	public AdminLeaveRequestController(HrmsUserDetailsService detailsService, LeaveRequestService leaveService) {
		super();
		this.detailsService = detailsService;
		this.leaveService = leaveService;
	}

	@GetMapping("/admin/leave-requests")
	public String index(@Param("keyword") String keyword, Model model, Authentication auth) {
		return findPaginated(1, keyword, model, auth);
	}

	@GetMapping("/admin/leave-request-form")
	public String showLeaveRequestForm(@Param("id") long id, Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		LeaveRequest leaveRequest = leaveService.findById(id);
		Account account = detailsService.findAccountByID(leaveRequest.getAccount().getId());

		model.addAttribute("account", account);
		model.addAttribute("leaveRequest", leaveRequest);
		model.addAttribute("auth", authAccount);
		model.addAttribute("pageTitle", "Leave Requests Form");
		return "/admin/leave-request-form";
	}

	@PostMapping("/admin/update-leave-form")
	public String updateLeaveRequest(@ModelAttribute("leaveRequest") LeaveRequest leaveRequest, Authentication auth,
			@RequestParam String action) {
		LeaveRequest updatedLeaveRequest = leaveService.findById(leaveRequest.getId());
		Account adminAccount = detailsService.findAccountByEmail(auth.getName());
		if (updatedLeaveRequest == null) {
			return "redirect:/admin/leave-requests";
		}

		System.out.println("Action : " + action);

		if (action.equals("approve")) {
			updatedLeaveRequest.setStatus("Approved");
		} else if (action.equals("reject")) {
			updatedLeaveRequest.setStatus("Rejected");
		}
		updatedLeaveRequest.setApprovedUserId(adminAccount.getId());
		leaveService.save(updatedLeaveRequest);

		return "redirect:/admin/leave-requests";
	}
	
	@GetMapping("/admin/leave-requests/{pageNo}")
	public String findPaginated(@PathVariable("pageNo") int pageNo, @Param("keyword") String keyword, Model model,
			Authentication auth) {
		int pageSize = 5;
		Page<LeaveRequest> page;

		page = leaveService.findPaginated(pageNo, pageSize, keyword);

		List<LeaveRequest> leaveRequests = page.getContent();
		
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		
		model.addAttribute("leaveRequests", leaveRequests);
		model.addAttribute("auth", authAccount);
		model.addAttribute("pageTitle", "Care HR | Leave Requests");
		
		model.addAttribute("currentPage", pageNo);
		model.addAttribute("totalPages", page.getTotalPages());
		model.addAttribute("totalItems", page.getTotalElements());
		model.addAttribute("keyword", keyword);

		return "/admin/leave-requests";
	}
}
