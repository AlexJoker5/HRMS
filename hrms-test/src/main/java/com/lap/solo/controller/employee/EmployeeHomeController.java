package com.lap.solo.controller.employee;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lap.solo.entity.Account;
import com.lap.solo.service.HrmsUserDetailsService;

@Controller
@RequestMapping("/em/dashboard")
public class EmployeeHomeController {
	
	private final HrmsUserDetailsService detailsService;	
	
	public EmployeeHomeController(HrmsUserDetailsService detailsService) {
		super();
		this.detailsService = detailsService;
	}

	@GetMapping
	public String index(Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth",authAccount);
		model.addAttribute("pageTitle","Dashboard");
		return "/em/home";
	}

}
