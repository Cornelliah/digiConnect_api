package cloud.exo.digiconnect.models;

import java.time.LocalDateTime;

import cloud.exo.digiconnect.constants.LogConstants;
import cloud.exo.digiconnect.constants.LogMarkers;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
@Slf4j
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column( nullable = false, length = 100)
	private String firstname;
	
	@Column( nullable = false, length = 100)
	private String lastname;
	
	@Column(  unique = true)
	private String email;
	private String password;
	

	@Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime createdAt;
	
	@Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime updatedAt;
	
	@PrePersist
	public void onCreate() {
		log.debug(LogMarkers.DB_TRANSACTION, LogConstants.USER_SAVE_PERSIST, this.firstname, this.lastname, this.email, this.password);
		createdAt = LocalDateTime.now();
		updatedAt= LocalDateTime.now();
	}
	
	@PreUpdate
	public void onUpdate() {
		log.debug(LogMarkers.DB_TRANSACTION, LogConstants.USER_SAVE_UPDATE, this.firstname, this.lastname, this.email, this.password);
		System.out.println("ici je suis dans le pre update");
		updatedAt= LocalDateTime.now();
	}
}


	
	



