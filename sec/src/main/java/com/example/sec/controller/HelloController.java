package com.example.sec.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {
	@GetMapping("/")
	private String index(Authentication authentication,Model model) {
		model.addAttribute("username", authentication==null?null:authentication.getName());
		return "index";
	}
	@GetMapping("/main")
	private String main() {
		return "index";
	}
	@GetMapping("/login")
	private String login() {
		return "login";
	}
	
	
	@GetMapping("/admin/list")
	private String admin() {
		return "admin";
	}
	@GetMapping("/user/list")
	private String user() {
		return "user";
	}
	@GetMapping("/access-denied")
	private String error403() {
		return "/error/403";
	}

	
}
