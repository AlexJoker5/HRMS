package com.lap.solo.controller.admin;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.boot.json.GsonJsonParser;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.JsonbHttpMessageConverter;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.JsonSerializable;
import com.google.gson.Gson;
import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.ContractInfo;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.entity.employee.JobProfileInfo;
import com.lap.solo.entity.employee.PrivateInfo;
import com.lap.solo.service.DepartmentService;
import com.lap.solo.service.HrmsUserDetailsService;
import com.lap.solo.service.JobProfileService;
import com.lap.solo.service.api.ServiceResponse;
import com.mysql.cj.xdevapi.JsonArray;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminDepartmentController {

	private final HrmsUserDetailsService detailsService;
	private final JobProfileService jobService;
	private final DepartmentService depService;

	public AdminDepartmentController(HrmsUserDetailsService detailsService, JobProfileService jobService,
			DepartmentService depService) {
		super();
		this.detailsService = detailsService;
		this.jobService = jobService;
		this.depService = depService;
	}

	@GetMapping("/admin/department")
	public String showDepartmentInfo(Model model, Authentication auth) {
		List<Department> departments = depService.findAll();

		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth", authAccount);

		model.addAttribute("pageTitle", "Care HR | Department");
		model.addAttribute("departments", departments);
		System.out.println("Department : " + departments);

		return "/admin/department";
	}

	@GetMapping("/admin/add-department")
	public String addDepartment(Model model, Authentication auth) {
		List<Account> accounts = jobService.findAllAccountByJob();
		List<String> jobs = jobService.findAllJobTitle();

		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth", authAccount);

		model.addAttribute("pageTitle", "Add Department");
		model.addAttribute("accounts", accounts);
		model.addAttribute("department", new Department());
		model.addAttribute("jobTitles", jobs);

		return "/admin/add-department";
	}

	@GetMapping("/admin/department/search")
	public String search(@RequestParam("keyword") String keyword, Model model, Authentication auth) {
		List<Department> searchResults = depService.findAllDepartmentsByKeyword(keyword);
		System.out.println("Keyword : " + keyword);
		System.out.println("searchResults : " + searchResults);
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth", authAccount);

		model.addAttribute("pageTitle", "Care HR | Department");

		model.addAttribute("departments", searchResults);
		return "/admin/department";
	}

	@GetMapping("/admin/edit-department")
	public String showEditEmployee(@Param("id") long id, Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth", authAccount);
		
		Optional<Department> department = depService.findById(id);
		List<Account> accounts = detailsService.findAccountsWithDepartment(department);

		model.addAttribute("department", department);
		model.addAttribute("departmentId",department.get().getId());
		model.addAttribute("accounts",accounts);
		model.addAttribute("pageTitle", "Edit Department");
		return "/admin/edit-department";
	}

}
