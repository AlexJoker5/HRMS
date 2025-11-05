package com.lap.solo.controller.admin;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lap.solo.entity.Account;
import com.lap.solo.service.HrmsUserDetailsService;

@Controller
@RequestMapping("/admin/dashboard")
public class AdminHomeController {
	
	private final HrmsUserDetailsService detailsService;	
	
	public AdminHomeController(HrmsUserDetailsService detailsService) {
		super();
		this.detailsService = detailsService;
	}

	@GetMapping
	public String index(Model model, Authentication auth) {
		Account authAccount = detailsService.findAccountByEmail(auth.getName());
		model.addAttribute("auth",authAccount);
		model.addAttribute("pageTitle","Admin Dashboard");
		return "/admin/home";
	}

}
