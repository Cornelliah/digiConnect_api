package cloud.exo.digiconnect.dtos;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponseDto {
	private Long id;
	private String firstname;
	private String lastname;
	private String email;
	private String password;
	private LocalDateTime createdAt;

}
