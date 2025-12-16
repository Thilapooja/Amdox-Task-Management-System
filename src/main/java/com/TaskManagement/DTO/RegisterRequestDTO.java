package com.TaskManagement.DTO;

import com.TaskManagement.Enum.Role;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDTO {
	public String userName;
	public String userOfficialEmail;
	public String password;
	public Role role;
	

}
