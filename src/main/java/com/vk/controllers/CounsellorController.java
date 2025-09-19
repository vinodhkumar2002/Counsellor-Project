package com.vk.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.server.Session;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.vk.dto.DashboardResponse;
import com.vk.entities.Counsellor;
import com.vk.service.CounsellorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellorController {
	@Autowired
	private CounsellorService counsellorService;
	
	@GetMapping("/")
	public String loginPage(Model model) {
		Counsellor counsellor=new Counsellor();
		//sending data from controller to ui
		model.addAttribute("counsellor",counsellor);
		return "index";
	}
	
	@PostMapping("/login")
		public String loginButton(Counsellor counsellor,Model model,HttpServletRequest request) {
		Counsellor c=counsellorService.login(counsellor.getEmail(),counsellor.getPassword());
		if(c==null) {
			System.out.println(c);
			model.addAttribute("error", "Invalid Credentials");
			return "index";
		}
		else {
			//if the login is valid we need to store the id in session for future actions we need to perform
			HttpSession session=request.getSession(true);
			session.setAttribute("counsellorId", c.getCounsellorId());
			
			return "redirect:/dashboard";
		}
		
	}
	@GetMapping("/register")
	public String registerPage(Model model) {
		Counsellor counsellor=new Counsellor();
		model.addAttribute("counsellor", counsellor);
		return "register";
	}
	
	@PostMapping("/register")
	public String registerButton(Counsellor counsellor,Model model) {
		Counsellor byEmail=counsellorService.findByEmail(counsellor.getEmail());
		if(byEmail!=null) {
			model.addAttribute("emsg","email already exists");
			return "register";
		}
		boolean success=counsellorService.saveCounsellor(counsellor);
		if(success) {
			model.addAttribute("smsg","successfully registered");
			return "register";
		}else {
			model.addAttribute("emsg","registration failed");
			return "register";
		}
	}
	
	@GetMapping("/logout")
	public String logout(HttpServletRequest request) {
		HttpSession session=request.getSession(false);
		session.invalidate();
		return "redirect:/";
	}
	
	@GetMapping("/dashboard")
	public String dashboard(HttpServletRequest request,Model model) {
		HttpSession session=request.getSession(false);
		Integer counsellorId=(Integer)session.getAttribute("counsellorId");
		
		DashboardResponse dashboardResponse=counsellorService.getDashboardInfo(counsellorId);
		model.addAttribute("dashboardInfo", dashboardResponse);
		return "dashboard";
	}


}
