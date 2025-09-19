package com.vk.service;

import java.util.Optional;

import com.vk.dto.DashboardResponse;
import com.vk.entities.Counsellor;

public interface CounsellorService {
	
	public Counsellor findByEmail(String email);
	
	public Counsellor login(String email,String password);
	
	public boolean saveCounsellor(Counsellor counsellor);
	
	public DashboardResponse getDashboardInfo(int counsellorId);

}
