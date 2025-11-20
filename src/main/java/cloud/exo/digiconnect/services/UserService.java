package cloud.exo.digiconnect.services;

import java.util.List;

import cloud.exo.digiconnect.dtos.UserRequestDto;
import cloud.exo.digiconnect.dtos.UserResponseDto;
import cloud.exo.digiconnect.models.User;

public interface UserService {
	
	
	UserResponseDto createUser(UserRequestDto user);
	
	UserResponseDto updateUser(Long id,UserRequestDto dto);
	
	UserResponseDto getUserById(Long id);
	
	UserResponseDto getUserByEmail(String email);
	
	List<User> getAllUsers();
	
	void deleteUser(Long id);
	
		
	
	
}
