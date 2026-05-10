//package com.example.TaskManagementTool.Service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.TaskManagementTool.DTO.UserProfileUpdateDTO;
//import com.example.TaskManagementTool.Entity.UserProfileUpdate;
//import com.example.TaskManagementTool.Repository.UserProfileUpdateRepository;
//
//@Service
//
//public class UserProfileUpdateService {
//
//	@Autowired
//	private UserProfileUpdateRepository userProfileUpdateRepo;;
//	
//	public UserProfileUpdateDTO updateUserProfile(UserProfileUpdateDTO userProfile) {
//		
//		if(userProfileUpdateRepo.findByUserEmail(userProfile.userEmail)).isPresent()){
//			throw new RuntimeException("Profile already exists :"+userProfile.userEmail );
//			
//			UserProfileUpdate profile= new UserProfileUpdate();
//			profile.setUserName(userProfile.userName);
//			profile.setUserEmail(userProfile.userEmail);
//			profile.setDesignation(userProfile.designation);
//			profile.setOrganizationName(userProfile.organizationName);
//			profile.setActive(true);
//			
//			userProfileUpdateRepo.save(profile);
//			
//			
//		}
//		private UserProfileUpdateDTO toDto(UserProfileUpdate user) {
//			
//			UserProfileUpdateDTO dto= new UserProfileUpdateDTO();
//			
//			dto.setUserName(user.getUserName());
//			dto.setUserEmail(user.getUserEmail());
//			dto.setDesignation(user.getDesignation());
//			dto.setDepartment(user.getDepartment());
//			dto.setOrganizationName(user.getOrganizationName());
//		
//	}
//	 
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
