package cloud.exo.digiconnect.services;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpSession;
import cloud.exo.digiconnect.dtos.AccountResponseDto;
import cloud.exo.digiconnect.dtos.LoginRequestDto;
import cloud.exo.digiconnect.dtos.RegisterRequestDto;
import cloud.exo.digiconnect.models.User;
import cloud.exo.digiconnect.repositories.UserRepository;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
  


    public ResponseEntity <AccountResponseDto> register(RegisterRequestDto request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
        	
            return ResponseEntity.badRequest()
                    .body(AccountResponseDto.builder()
                            .message("Un utilisateur existe déjà avec cette adresse mail")
                            .build());
        }


        User user = User.builder()
                .firstname(request.getFirstname())
                .lastname(request.getLastname())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();


        userRepository.save(user);


        return ResponseEntity.ok(
                AccountResponseDto.builder()
                        .message("Utilisateur enregistré avec succès")
                        .build()
        );
    }


    @Override
    public ResponseEntity<AccountResponseDto> login(LoginRequestDto request, HttpSession session) {
    	
        if (request.getEmail() == null || request.getPassword() == null) {
            throw new IllegalArgumentException("Email et mot de passe sont obligatoires");
        }

       
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Aucun utilisateur trouvé avec l'email " + request.getEmail()));

        
        if (!request.getPassword().equals(user.getPassword())) {
        	
        	 return ResponseEntity.badRequest()
                     .body(AccountResponseDto.builder()
                             .message("Mot de passe incorrect ")
                             .build());
        }

      
        
       
        session.setAttribute("user", user);

        return ResponseEntity.ok(
                AccountResponseDto.builder()
                        .message("Connexion réussie")
                        .build()
        );
    }
    
    @Override
    public ResponseEntity<AccountResponseDto> logout(HttpSession session) {
        if (session != null) {
            session.invalidate(); 
        }

        return ResponseEntity.ok(
                AccountResponseDto.builder()
                        .message("Déconnexion réussie")
                        .build()
        );
    }
    }
