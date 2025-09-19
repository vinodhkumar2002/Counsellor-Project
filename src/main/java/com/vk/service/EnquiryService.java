package com.vk.service;

import java.util.List;

import com.vk.dto.ViewEnqFilters;
import com.vk.entities.Enquiry;

public interface EnquiryService {
	
	public boolean addEnquiry(Enquiry enquiry,int counsellorId);
	
	public List<Enquiry> getAllEnquiries(int counsellorId);
	
	public List<Enquiry> filterEnquiries(ViewEnqFilters enquiriesFilter,int counsellorId);
	
	public Enquiry getEnquiryById(int enquiryId);

}
