package com.vk.repositories;

import java.util.Optional;

import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.stereotype.Repository;

import com.vk.entities.Counsellor;

@Repository
public interface CounsellorRepositroy extends JpaRepository<Counsellor,Integer>{
	
	public Counsellor findByEmail(String email);

	public Counsellor findByEmailAndPassword(String email,String password);
}
