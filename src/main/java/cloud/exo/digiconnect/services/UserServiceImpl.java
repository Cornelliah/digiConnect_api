package cloud.exo.digiconnect.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import cloud.exo.digiconnect.constants.LogConstants;
import cloud.exo.digiconnect.constants.LogMarkers;
import cloud.exo.digiconnect.dtos.UserRequestDto;
import cloud.exo.digiconnect.dtos.UserResponseDto;
import cloud.exo.digiconnect.models.User;
import cloud.exo.digiconnect.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class UserServiceImpl implements UserService{
	
	private final UserRepository userRepository;

	@Override
	public UserResponseDto createUser(UserRequestDto dto) {
		
		log.info(LogMarkers.USER_OPERATION, LogConstants.USER_CREATION_START);
		
		validateUserData(dto);
		
		if(userRepository.findByEmail(dto.getEmail()).isPresent()) {
			throw new IllegalArgumentException("L'utilisateur existe déjà dans la base de données");
		}
		
		User user = User.builder()
				.firstname(dto.getFirstname())
				.lastname(dto.getLastname())
				.email(dto.getEmail())
				.password(dto.getPassword())
				.createdAt(LocalDateTime.now())
				.build();
		
		
		
		
		User savedUser = userRepository.save(user);	
		
		
		
		return UserResponseDto.builder()
				.id(savedUser.getId())
				.firstname(savedUser.getFirstname())
				.lastname(savedUser.getLastname())
				.email(savedUser.getEmail())
				.password(savedUser.getPassword())
				.createdAt(savedUser.getCreatedAt())
				.build();
	}

	

	private void validateUserData(UserRequestDto dto) {
		if(dto == null) {
			throw new IllegalArgumentException("L'utilisateur ne peut être null");
		}
		
		if(!StringUtils.hasText(dto.getFirstname())) {
			throw new IllegalArgumentException("Le prénom de l'utilisateur est obligatoire");
		}
		
		if(!StringUtils.hasText(dto.getLastname())) {
			throw new IllegalArgumentException("Le nom de l'utilisateur est obligatoire");
		}
		if(!StringUtils.hasText(dto.getEmail())) {
			throw new IllegalArgumentException("L'email de l'utilisateur est obligatoire");
		}
		if(!StringUtils.hasText(dto.getPassword())) {
			throw new IllegalArgumentException("Le mot de passe de l'utilisateur est obligatoire");
		}
		
		
		
	
	}
	
@Override
public UserResponseDto updateUser(Long id, UserRequestDto dto) {
		
    if (id == null) {
        throw new IllegalArgumentException("L'ID de l'utilisateur ne peut être null");
    }
    if (dto == null) {
        throw new IllegalArgumentException("Les données de mise à jour ne peuvent être null");
    }

    User existing = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable"));

   
    if (StringUtils.hasText(dto.getFirstname())) {
        existing.setFirstname(dto.getFirstname());
    }
    if (StringUtils.hasText(dto.getLastname())) {
        existing.setLastname(dto.getLastname());
    }
    if (StringUtils.hasText(dto.getEmail())) {
        existing.setEmail(dto.getEmail());
    }
    if (StringUtils.hasText(dto.getPassword())) {
        existing.setPassword(dto.getPassword());
    }

    existing.setUpdatedAt(LocalDateTime.now());

    User savedUser = userRepository.save(existing);

    return UserResponseDto.builder()
            .id(savedUser.getId())
            .firstname(savedUser.getFirstname())
            .lastname(savedUser.getLastname())
            .email(savedUser.getEmail())
            .createdAt(savedUser.getCreatedAt())
            .build();
}


	@Override
    public UserResponseDto getUserById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("L'ID de l'utilisateur ne peut pas être null");
        }

        User user= userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aucun utilisateur trouvé avec l'ID " + id));
        
        return UserResponseDto.builder()
                .id(user.getId())
                .firstname(user.getFirstname())
                .lastname(user.getLastname())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
	
	}

	@Override
	public List<User> getAllUsers() {	
		
		List<User> users = userRepository.findAll();
	    
	    if (users.isEmpty()) {
	        throw new IllegalArgumentException("Aucun utilisateur trouvé dans la base de données");
	    }
	    
	    return users;	                
	    }

	@Override
	public void deleteUser(Long id) {	
		if (id == null) {
            throw new IllegalArgumentException("L'ID de l'utilisateur ne peut pas être null");
        }
		
		  if (!userRepository.existsById(id)) {
		        throw new IllegalArgumentException("Aucun utilisateur trouvé avec l'ID " + id);
		    }
		userRepository.deleteById(id);
	}



	@Override
	public UserResponseDto getUserByEmail(String email) {
	    if (email == null || email.isBlank()) {
	        throw new IllegalArgumentException("L'email de l'utilisateur ne peut pas être null ou vide");
	    }

	    User user = userRepository.findByEmail(email)
	            .orElseThrow(() -> new IllegalArgumentException("Aucun utilisateur trouvé avec l'email " + email));

	    return UserResponseDto.builder()
	            .id(user.getId())
	            .firstname(user.getFirstname())
	            .lastname(user.getLastname())
	            .email(user.getEmail())
	            .createdAt(user.getCreatedAt())
	            .build();
	}

	}

	
	
	
	
	
