package com.TaskManagement.DTO;
//No annotation required because it only going to return response of user login(login request)
public class AuthResponseDTO {
	public String token;
	public String message;
	
//	Constructor has to be created or else token cant be called
	public AuthResponseDTO() {}
	public AuthResponseDTO(String token,String message) {
		this.token=token;
		this.message=message;
	}

}
