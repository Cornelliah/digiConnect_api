package cloud.exo.digiconnect;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import cloud.exo.digiconnect.models.User;
import cloud.exo.digiconnect.repositories.UserRepository;

@SpringBootApplication
public class DigiApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DigiApiApplication.class, args);
		System.out.println("Lancement du main");
	}
	

	@Bean
	CommandLineRunner initDatabase(UserRepository userRepository) {
		return args -> {
			System.out.println("Lancement de l'init de la BDD");
			User user1 = User.builder()
					.firstname("Marie")
					.lastname("Michel")
					.email("mariemichel@gmail.com")
					.password("monMotDePasse1234")
					.build();
			
			User user2 = User.builder()
					.firstname("Jean")
					.lastname("Ghnia")
					.email("jeanghnia@example.com")
					.password("monMotDePasse5678")
					.build();
			
			userRepository.save(user1);
			userRepository.save(user2);
			
			
			
		};
	}

}
