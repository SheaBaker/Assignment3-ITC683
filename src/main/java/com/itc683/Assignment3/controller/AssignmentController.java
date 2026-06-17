package com.itc683.Assignment3.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;

@Controller 
public class AssignmentController {
	@GetMapping("/")
	
	public String showPage(Model model) {
		model.addAttribute("name", "Shea");
		model.addAttribute("major", "Cybersecurity");
		model.addAttribute("serverTime", LocalTime.now());
		model.addAttribute("serverDate", LocalDate.now());
		return "index";
	}}
