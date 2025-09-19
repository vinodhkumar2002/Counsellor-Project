package com.vk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.vk.dto.ViewEnqFilters;
import com.vk.entities.Counsellor;
import com.vk.entities.Enquiry;
import com.vk.repositories.CounsellorRepositroy;
import com.vk.repositories.EnquiryRepository;

import io.micrometer.common.util.StringUtils;
@Service
public class EnquiryServiceImpl implements EnquiryService {
	
	@Autowired
	private CounsellorRepositroy counsellorRepo;
	@Autowired
	private EnquiryRepository enquiryRepo;

	@Override
	public boolean addEnquiry(Enquiry enquiry, int counsellorId) {
		Counsellor counsellor=counsellorRepo.findById(counsellorId).orElse(null);
		if(counsellor!=null) {
			enquiry.setCounsellor(counsellor);
			enquiryRepo.save(enquiry);
			return true;
		}
		return false;
	}

	@Override
	public List<Enquiry> getAllEnquiries(int counsellorId) {
		List<Enquiry> enqs=enquiryRepo.findEnquiriesByCounsellorId(counsellorId);
		return enqs;
	}

	@Override
	public List<Enquiry> filterEnquiries(ViewEnqFilters enquiriesFilter, int counsellorId) {
		//Query By Example
		
		Enquiry enq=new Enquiry();
		
		if(StringUtils.isNotEmpty(enquiriesFilter.getClassMode())) {
			enq.setClassMode(enquiriesFilter.getClassMode());
		}
		if(StringUtils.isNotEmpty(enquiriesFilter.getCourseName())) {
			enq.setCourseName(enquiriesFilter.getCourseName());
		}
		
		if(StringUtils.isNotEmpty(enquiriesFilter.getEnquiryStatus())) {
			enq.setEnquiryStatus(enquiriesFilter.getEnquiryStatus());
		}
		Counsellor counsellor=counsellorRepo.findById(counsellorId).orElse(null);
		
		enq.setCounsellor(counsellor);
		
		Example<Enquiry> of=Example.of(enq);
		
		List<Enquiry> enqList=enquiryRepo.findAll(of);
		
		
		return enqList;
	}

	@Override
	public Enquiry getEnquiryById(int enquiryId) {
		Enquiry enq=enquiryRepo.findById(enquiryId).orElse(null);
		return enq;
	}

}
