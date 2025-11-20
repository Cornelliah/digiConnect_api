package cloud.exo.digiconnect.services;



import org.springframework.http.ResponseEntity;

import cloud.exo.digiconnect.dtos.AccountResponseDto;
import cloud.exo.digiconnect.dtos.LoginRequestDto;
import cloud.exo.digiconnect.dtos.RegisterRequestDto;
import jakarta.servlet.http.HttpSession;

public interface AuthService {
	
	 public ResponseEntity <AccountResponseDto> register(RegisterRequestDto request);
	 public ResponseEntity <AccountResponseDto> login(LoginRequestDto request,HttpSession session);
	 public ResponseEntity<AccountResponseDto> logout(HttpSession session);
}
