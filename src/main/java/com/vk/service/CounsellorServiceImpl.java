package com.vk.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vk.dto.DashboardResponse;
import com.vk.entities.Counsellor;
import com.vk.entities.Enquiry;
import com.vk.repositories.CounsellorRepositroy;
import com.vk.repositories.EnquiryRepository;

@Service

public class CounsellorServiceImpl implements CounsellorService{
	
	@Autowired
	private CounsellorRepositroy counsellorRepo;
	
	@Autowired
	private EnquiryRepository enquiryRepo;

	@Override
	public Counsellor login(String email, String password) {
		Counsellor counsellor=counsellorRepo.findByEmailAndPassword(email,password);
		
			return counsellor;
		
	}

	@Override
	public boolean saveCounsellor(Counsellor counsellor) {
		
		Counsellor savedCounsellor=counsellorRepo.save(counsellor);
		if(null!=savedCounsellor.getCounsellorId())
			return true;
			
		return false;
		
		
	}

	@Override
	public DashboardResponse getDashboardInfo(int counsellorId) {
			
		DashboardResponse dashboardResponse=new DashboardResponse();
		
		List<Enquiry> enqList=enquiryRepo.findEnquiriesByCounsellorId(counsellorId);
		
		int totalEnquiries=enqList.size();
		int enrolledEnquiries=enqList.stream()
				.filter(e->e.getEnquiryStatus().equals("Enrolled"))
				.collect(Collectors.toList())
				.size();

		int openEnquiries=enqList.stream()
				.filter(e->e.getEnquiryStatus().equals("Open"))
				.collect(Collectors.toList())
				.size();
		int lostEnquiries=enqList.stream()
				.filter(e->e.getEnquiryStatus().equals("Lost"))
				.collect(Collectors.toList())
				.size();
		
		dashboardResponse.setTotalEnquiries(totalEnquiries);
		dashboardResponse.setEnrolledEnquiries(enrolledEnquiries);
		dashboardResponse.setOpenEnquiries(openEnquiries);
		dashboardResponse.setLostEnquiries(lostEnquiries);
		return dashboardResponse;
	}

	@Override
	public Counsellor findByEmail(String email) {
		
		return counsellorRepo.findByEmail(email);
	}

}
