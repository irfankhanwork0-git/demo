package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.entity.User;

import jakarta.servlet.http.HttpSession;


@Controller
public class HomeController {
	
	@GetMapping("/")
	public String home(){
		return "home";
	}
	
	@GetMapping("/admin")
	public String admin(){
		return "admin";
	}

	
	@GetMapping("/register")
	public String register(HttpSession session) {
		User user=
				(User) session.getAttribute("user");
		if(user !=null) {
			return "redirect:/dashboard";
		}
		return "register";
	}
	
	@GetMapping("/login")
	public String login(HttpSession session) {
			User user=
					(User) session.getAttribute("user");
			if(user !=null) {
				return "redirect:/dashboard";
			}
		return "login";
}
	
	
	
}