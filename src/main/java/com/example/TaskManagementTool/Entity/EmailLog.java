package com.example.TaskManagementTool.Entity;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="email_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailLog {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long id;
	
	private String recipientEmaill;
	private String subject;
	@Column(length= 5000)
	private String body;
	
	private boolean sentStatus;
	private LocalDateTime sentAt= LocalDateTime.now();
	
	public EmailLog(String recipientEmaill, String subject, String body, boolean sentStatus) {
		this.recipientEmaill= recipientEmaill;
		this.subject= subject;
		this.body= body;
		this.sentStatus= sentStatus;
	}
}












































