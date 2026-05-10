package com.example.TaskManagementTool.Security;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.TaskManagementTool.Entity.UserAuth;
import com.example.TaskManagementTool.Enum.Permission;
import com.example.TaskManagementTool.Repository.UserAuthRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{

	@Autowired
	private UserAuthRepository userRepo;
	
	@Override
	public UserDetails loadUserByUsername(String userOfficialEmail) throws UsernameNotFoundException {
		
		UserAuth user= userRepo.findByUserOfficialEmail(userOfficialEmail)
				.orElseThrow(() -> new UsernameNotFoundException("user not found"));
		
		return new org.springframework.security.core.userdetails.User(
				user.getUserOfficialEmail(), 
				user.getPassword(), 
				Collections.emptyList());
	}

	public UserDetails loadUserByEmail(String userOfficialEmail) throws Exception {
		return loadUserByUsername(userOfficialEmail);
	}

}
