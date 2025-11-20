package cloud.exo.digiconnect.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cloud.exo.digiconnect.dtos.AccountResponseDto;
import cloud.exo.digiconnect.dtos.LoginRequestDto;
import cloud.exo.digiconnect.dtos.RegisterRequestDto;
import cloud.exo.digiconnect.dtos.UserRequestDto;
import cloud.exo.digiconnect.dtos.UserResponseDto;
import cloud.exo.digiconnect.models.User;
import cloud.exo.digiconnect.services.AuthService;
import cloud.exo.digiconnect.services.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    @GetMapping("/test")
    public String testUserController() {
        return "User Controller Response OK";
    }

  
    @PostMapping("/new")
    public ResponseEntity<?> createUser(@RequestBody UserRequestDto user) {
        
    	try {
            UserResponseDto createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Erreur interne", "details", e.getMessage()));
        }
    }

   
    @PostMapping("/register")
    public ResponseEntity<AccountResponseDto> register(@RequestBody RegisterRequestDto request) {
        return authService.register(request);
    }

   
    @PostMapping("/login")
    public ResponseEntity<AccountResponseDto> login(@RequestBody LoginRequestDto request, HttpSession session) {
        return authService.login(request, session);
    }
    
    
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        if (session != null) {
            session.invalidate(); 
        }
        return ResponseEntity.ok(Map.of("message", "Déconnexion réussie"));
    }

   
    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();

           
            List<UserResponseDto> userDtos = users.stream()
                    .map(user -> UserResponseDto.builder()
                            .id(user.getId())
                            .firstname(user.getFirstname())
                            .lastname(user.getLastname())
                            .email(user.getEmail())
                            .createdAt(user.getCreatedAt())
                            .build())
                    .toList();

            return ResponseEntity.ok(userDtos);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            UserResponseDto user = userService.getUserById(id);
            return ResponseEntity.ok(user);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserRequestDto dto) {
        try {
            UserResponseDto updatedUser = userService.updateUser(id, dto);
            return ResponseEntity.ok(updatedUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Erreur interne", "details", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok(Map.of("message", "Utilisateur supprimé avec succès"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }
}
