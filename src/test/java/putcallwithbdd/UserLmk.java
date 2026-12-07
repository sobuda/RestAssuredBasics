package putcallwithbdd;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public @Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

class UserLmk {

	private String name;
	private String email;
	private String gender;
	private String status;
	
}
