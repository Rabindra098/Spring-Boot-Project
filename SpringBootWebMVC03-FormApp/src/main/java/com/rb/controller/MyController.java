package com.rb.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.rb.binding.User;

@Controller
public class MyController {

	@GetMapping("/")
	public String lodeForm() {
		return "index";
	}
	@PostMapping("/user")
	public String handleSubmitBtn(User user,Model model) {
		System.out.println(user);
		model.addAttribute("msg","User Saved");
		return "index";
	}
	
}
