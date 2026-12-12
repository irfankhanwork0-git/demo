package com.example.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {
	
	@Autowired
	private UserRepository repo;
	
	@PostMapping("/saveUser")
	public String saveUser(User user) {
		user.setRole("USER");
		repo.save(user);
		return "redirect:/login";
	}
	
	@PostMapping("/loginUser")
	public String loginUser(
			@RequestParam String email,
			@RequestParam String password,
			
			HttpSession session
		){
		
		Optional<User>user=
				repo.findByEmail(email);
		if(user.isPresent()) {
			
			User dbUser=user.get();
			
			if(dbUser.getPassword()
					.equals(password)) {
				session.setAttribute("user", dbUser);
				if(dbUser.getRole().equals("ADMIN")) {
					return "redirect:/admin";
				}else {
					return "redirect:/dashboard";
				}
			}
		}
		return "redirect:/login";
	}
	
	@GetMapping("/dashboard")
	public String dashboard(
			
			HttpSession session,
			Model model
		){
		
		User user=
				(User) session.getAttribute("user");
		if(user==null) {
			return "redirect:/login";
		}
		model.addAttribute("user",user);
		
		return "dashboard";
		
	}
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:login";
	}
	
	@GetMapping("/users")
	public String users(HttpSession session,Model model) {
		User user
			=(User)session.getAttribute("user");
		
		if(user==null || !user.getRole().equals("ADMIN")){
			return "redirect:/login";
		}
		model.addAttribute("users",repo.findAll());
		
		model.addAttribute("totalUsers",repo.count());
		
		return "users";
		
	}

}