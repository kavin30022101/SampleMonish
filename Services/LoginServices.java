package Services;
import DTO.LoginDTO;
import Repository.LoginRepository;

public class LoginServices {
	public boolean isAvailable(LoginDTO l) {
		LoginRepository lr=new LoginRepository();
		if (lr.findUsername(l.getUsername()))
			return true;
		return false;
	}

}
