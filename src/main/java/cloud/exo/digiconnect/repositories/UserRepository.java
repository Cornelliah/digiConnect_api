package cloud.exo.digiconnect.repositories;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cloud.exo.digiconnect.models.User;


public interface UserRepository extends JpaRepository<User, Long>{
	
	Optional<User> findByFirstnameAndLastname(String firstname, String lastname);

	Optional<User> findByEmail(String email);
	
	

	

	
}
