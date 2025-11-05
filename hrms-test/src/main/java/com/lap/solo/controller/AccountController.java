package com.lap.solo.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.lap.solo.entity.Account.Role;
import com.lap.solo.repository.AccountRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class AccountController {
	
	private final AccountRepository repo;

	public AccountController(AccountRepository repo) {
		this.repo = repo;
	}
	
	SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();

	
	@GetMapping("/test")
	public String test(Model model) {
		System.out.println("Test");
		model.addAttribute("pageTitle","Test");
		return "test";
	}
	
	@GetMapping("/logout")
	public String performLogout(Authentication authentication, HttpServletRequest request, HttpServletResponse response) {
		System.out.println("Log out starts");
	    // .. perform logout
		
	    this.logoutHandler.logout(request, response, authentication);
	    return "redirect:/";
	}
	
	@GetMapping("/login")
	public String showLoginPage(Model model) {
		System.out.println("Show login works");
		
		model.addAttribute("pageTitle","Dashboard");
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		if(authentication == null || authentication instanceof AnonymousAuthenticationToken) {
			System.out.println("Return Login Page");
			return "login";
		}
		System.out.println("Authentication : " + authentication);
		
		System.out.println("No return No login page.");
		
		return "redirect:/index";				
	}

}
