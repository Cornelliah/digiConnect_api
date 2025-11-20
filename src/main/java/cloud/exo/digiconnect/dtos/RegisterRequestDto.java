package cloud.exo.digiconnect.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RegisterRequestDto {
private String firstname;
private String lastname;
private String email;
private String password;

}