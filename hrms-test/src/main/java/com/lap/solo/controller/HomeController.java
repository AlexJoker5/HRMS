package com.lap.solo.controller;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lap.solo.entity.Account.Role;
import com.lap.solo.repository.AccountRepository;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class HomeController {

	private final AccountRepository repo;

	public HomeController(AccountRepository repo) {
		super();
		this.repo = repo;
	}
	
	
	@GetMapping("/home")
	public String index(HttpServletRequest req, Model model) {
		System.out.println("Home");
		return repo.findByEmail(req.getRemoteUser()).map(a -> {
			req.getSession(true).setAttribute("LoginUser", a);
			if(a.getRole() == Role.HR || a.getRole() == Role.ADMIN ) {
				System.out.println("Admin");
				return "redirect:/admin/dashboard";
			} else {
				System.out.println("Employee");
				return "redirect:/em/dashboard";
			}
		}).orElseThrow(() -> new UsernameNotFoundException("Illegal User!"));
	}
	
	@GetMapping("/leave-requests")
	public String showLeaveRequests(HttpServletRequest req, Model model) {
		System.out.println("Home");
		return repo.findByEmail(req.getRemoteUser()).map(a -> {
			req.getSession(true).setAttribute("LoginUser", a);
			if(a.getRole() == Role.HR || a.getRole() == Role.ADMIN ) {
				System.out.println("Admin");
				return "redirect:/admin/leave-requests";
			} else {
				System.out.println("Employee");
				return "redirect:/em/leave-requests";
			}
		}).orElseThrow(() -> new UsernameNotFoundException("Illegal User!"));
	}


}
