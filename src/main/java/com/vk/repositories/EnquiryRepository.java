package com.vk.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vk.entities.Enquiry;

import jakarta.persistence.Entity;

@Repository
public interface EnquiryRepository extends JpaRepository<Enquiry,Integer>{
	
	 @Query(value = "SELECT * FROM enquiry e WHERE e.counsellor_id = :counsellorId", nativeQuery = true)
	public List<Enquiry> findEnquiriesByCounsellorId(@Param("counsellorId") Integer counsellorId);

}
