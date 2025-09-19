package com.vk.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vk.dto.ViewEnqFilters;
import com.vk.entities.Enquiry;
import com.vk.service.EnquiryService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnquiryController {
	
	@Autowired
	private EnquiryService enquiryService;
	
	
	
	@GetMapping("/enquiry")
	public String addEnquiryPage(Model model) {
		Enquiry enquiry=new Enquiry();
		model.addAttribute("enquiry", enquiry);
		return "enquiry";
		
	}
	
	@PostMapping("/addEnquiry")
		public String addEnquiryButton(Enquiry enquiry,Model model,HttpServletRequest req) {
		HttpSession currentSession=req.getSession(false);
			boolean isSaved=enquiryService.addEnquiry(enquiry,(Integer)currentSession.getAttribute("counsellorId") );
			if(isSaved) 
				model.addAttribute("smsg", "Enquiry Added successfully");
			
			else 
				model.addAttribute("emsg", "Failed to add enquiry");
				
			
			return "enquiry";
		}
	
	@GetMapping("/allEnquiries")
	public String allEnquiries(Model model,HttpServletRequest req) {
		HttpSession currentSession=req.getSession(false);
		List<Enquiry> allEnqs=enquiryService.getAllEnquiries((Integer)currentSession.getAttribute("counsellorId"));
		model.addAttribute("enqList", allEnqs);
		ViewEnqFilters filter=new ViewEnqFilters();
		model.addAttribute("viewEnqFilters",filter);
		return "allEnquiries";
	}
	
	@PostMapping("/filter-enqs")
	public String filterEnqs(ViewEnqFilters filter,HttpServletRequest req,Model model) {
		HttpSession session=req.getSession(false);
		Integer counsellorId=(Integer)session.getAttribute("counsellorId");
		List<Enquiry> filteredList=enquiryService.filterEnquiries(filter, counsellorId);
		model.addAttribute("enqList", filteredList);
		
		return "allEnquiries";
	}
	
	@GetMapping("/edit-enqs")
	public String editEnqs(@RequestParam("enqId") Integer enqId,Model model) {
		Enquiry enquiry=enquiryService.getEnquiryById(enqId);
		model.addAttribute("enquiry",enquiry);
		return "enquiry";
		
	}
	
}
