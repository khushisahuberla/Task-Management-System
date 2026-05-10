package com.example.TaskManagementTool.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.TaskManagementTool.DTO.AuthResponseDTO;
import com.example.TaskManagementTool.DTO.LoginRequestDTO;
import com.example.TaskManagementTool.DTO.RegisterRequestDTO;
import com.example.TaskManagementTool.Entity.UserAuth;
import com.example.TaskManagementTool.Repository.UserAuthRepository;
import com.example.TaskManagementTool.Security.JWTUtil;
import com.example.TaskManagementTool.Security.TokenBlockService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserAuthService {
 
	@Autowired
	private JWTUtil jwtUtil; 
	@Autowired
	private UserAuthRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private EmailLogService emailService;
	
	@Autowired
	private TokenBlockService tokenBlock;
	
	public AuthResponseDTO register(RegisterRequestDTO register) {
		
		Optional<UserAuth>exist= userRepo.findByUserOfficialEmail(register.getUserOfficialEmail());
		if(exist.isPresent()) {
			throw new RuntimeException("User already exist");
		}
		UserAuth user= new UserAuth();
		user.setUserName(register.getUserName());
		user.setUserOfficialEmail(register.getUserOfficialEmail());
		user.setPassword(passwordEncoder.encode(register.getPassword()));
	    user.setRole(register.getRole());
	    
	    userRepo.save(user);
	    
	    String token = jwtUtil.generateToken(user);
	    return new AuthResponseDTO(token, "user registered succesfully");
	}
	public String login(LoginRequestDTO login) {
		
		UserAuth user= userRepo.findByUserOfficialEmail(login.getUserOfficialEmail())
				.orElseThrow(()-> new RuntimeException("User not found"));
		
		if(!passwordEncoder.matches(login.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid credential");
		}
		return jwtUtil.generateToken(user);
	}
	
	public void forgotPassword(String email) {
		
		UserAuth user= userRepo.findByUserOfficialEmail(email).orElseThrow(()-> new RuntimeException("user not found"));
		
		String token= UUID.randomUUID().toString();
		
		user.setResetToken(token);
		user.setResetTokenExpire(new Date(System.currentTimeMillis()*10*60*1000));		
		userRepo.save(user);
		
		emailService.sentResetPasswordEmail(email, token);
	
	}
	public void resetPassword(String token, String newPassword) {
		
		UserAuth user= userRepo.findByResetToken(token).orElseThrow(()-> new RuntimeException("Invalid token"));
		
		if(user.getResetTokenExpire().before(new Date())){
			
			throw new RuntimeException("Token got expired");
		}
		
		user.setPassword(passwordEncoder.encode(newPassword));
		user.setResetToken(null);
		user.setResetTokenExpire(null);
		
		userRepo.save(user);
	}
	
	public String logout(HttpServletRequest request) {
		
		String header= request.getHeader("Authorization");
		String token= jwtUtil.extractToken(header);
		
		if(token!=null) {
			tokenBlock.blockListToken(token);
		}
		return "Logged Out Successfully ";
	}
}


























