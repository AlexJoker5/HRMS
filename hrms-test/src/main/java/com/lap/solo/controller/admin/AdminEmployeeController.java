package com.lap.solo.controller.admin;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.ContractInfo;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.entity.employee.PrivateInfo;
import com.lap.solo.entity.employee.JobProfileInfo;
import com.lap.solo.service.ContractInfoService;
import com.lap.solo.service.DepartmentService;
import com.lap.solo.service.HrmsUserDetailsService;
import com.lap.solo.service.JobProfileService;
import com.lap.solo.service.PrivateInfoService;

@Controller
public class AdminEmployeeController {

	private final HrmsUserDetailsService detailsService;
	private final PasswordEncoder passwordEncoder;
	private final DepartmentService depService;
	private final PrivateInfoService privateService;
	private final JobProfileService jobService;
	private final ContractInfoService contractService;

	public AdminEmployeeController(HrmsUserDetailsService detailsService, PasswordEncoder passwordEncoder,
			DepartmentService depService, PrivateInfoService privateService,
			JobProfileService jobService, ContractInfoService contractService) {
		this.detailsService = detailsService;
		this.passwordEncoder = passwordEncoder;
		this.depService = depService;
		this.privateService = privateService;
		this.jobService = jobService;
		this.contractService = contractService;
	}

	@GetMapping("/admin/employee")
	public String showEmployeeInfo(@Param("keyword") String keyword, Model model, Authentication auth) {
		return findPaginated(1, keyword, model, auth);
	}

	@GetMapping("/admin/add-employee")
	public String showAddEmployee(Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth", authAccount);
		List<Department> departments = depService.findAll();

		model.addAttribute("pageTitle", "Add Employee");
		model.addAttribute("account", new Account());
		model.addAttribute("departments", departments);
		model.addAttribute("privateInfo", new PrivateInfo());
		model.addAttribute("jobProfileInfo", new JobProfileInfo());
		model.addAttribute("contractInfo", new ContractInfo());
		return "/admin/add-employee";
	}

	@PostMapping("/admin/add-employee")
	public String createEmployee(@ModelAttribute Account account, @ModelAttribute ContractInfo contractInfo,
			@ModelAttribute PrivateInfo privateInfo, @ModelAttribute JobProfileInfo jobProfileInfo) {
		// detailsService.save(account,contractInfo,privateInfo, workProfileInfo);
		account.setPassword(passwordEncoder.encode(account.getPassword()));
		privateInfo.setAge(detailsService.calculateAge(privateInfo.getDateOfBirth()));
		try {
			detailsService.saveAll(account, privateInfo, jobProfileInfo, contractInfo);
		} catch (Exception e) {
			System.out.println("Exception : " + e);
		}
		return "redirect:/admin/employee";
	}
	
	@PostMapping("/admin/update-employee")
	public String updateEmployee(@ModelAttribute Account account, @ModelAttribute PrivateInfo privateInfo,
			@ModelAttribute JobProfileInfo jobProfileInfo, @ModelAttribute ContractInfo contractInfo) {
		// detailsService.save(account,contractInfo,privateInfo, workProfileInfo);
		account.setPassword(passwordEncoder.encode(account.getPassword()));
		privateInfo.setAge(detailsService.calculateAge(privateInfo.getDateOfBirth()));
		//System.out.println("Contract Info : " + contractInfo);
		try {
			detailsService.saveAccount(account, privateInfo, jobProfileInfo, contractInfo);
		} catch (Exception e) {
			System.out.println("Exception : " + e);
		}
		return "redirect:/admin/employee";
	}

	@GetMapping("/admin/employee/{pageNo}")
	public String findPaginated(@PathVariable("pageNo") int pageNo, @Param("keyword") String keyword, Model model,
			Authentication auth) {
		int pageSize = 5;
		Page<Account> page;

		page = detailsService.findPaginated(pageNo, pageSize, keyword);

		List<Account> accounts = page.getContent();

		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth", authAccount);
		model.addAttribute("pageTitle", "Care HR | Employee");
		model.addAttribute("currentPage", pageNo);
		model.addAttribute("totalPages", page.getTotalPages());
		model.addAttribute("totalItems", page.getTotalElements());
		model.addAttribute("keyword", keyword);
		model.addAttribute("accounts", accounts);

		return "/admin/employee";
	}

	@GetMapping("/admin/edit-employee")
	public String showEditEmployee(@Param("id") long id, Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth", authAccount);

		Account account = detailsService.findAccountByID(id);
		PrivateInfo privateInfo = privateService.findByAccountId(id);
		JobProfileInfo jobInfo = jobService.findByAccountId(id);
		ContractInfo contractInfo = contractService.findByAccountId(id);
		if (privateInfo == null)
			privateInfo = new PrivateInfo();
		if (jobInfo == null)
			jobInfo = new JobProfileInfo();
		if (contractInfo == null)
			contractInfo = new ContractInfo();
		List<Department> departments = depService.findAll();
		
		model.addAttribute("departments", departments);
		model.addAttribute("pageTitle", "Edit Employee");
		model.addAttribute("account", account);
		model.addAttribute("privateInfo", privateInfo);
		model.addAttribute("jobProfileInfo", jobInfo);
		model.addAttribute("contractInfo", contractInfo);
		return "/admin/edit-employee";
	}
}
