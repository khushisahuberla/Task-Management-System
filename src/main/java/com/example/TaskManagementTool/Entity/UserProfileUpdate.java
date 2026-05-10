package com.example.TaskManagementTool.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="user_profile_update")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileUpdate {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
    
	@Column(unique=true,nullable=false)
	private String userEmail;
	
	@Column(nullable=false)
	private String userName;
	
	private String department;
	private String designation;
	private String organizationName;
	
	private boolean active=true;
	private LocalDateTime createAt= LocalDateTime.now();
	
	
	
	
	
	
	
}
