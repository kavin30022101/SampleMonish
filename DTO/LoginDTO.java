package DTO;

public class LoginDTO {
	private String Username;
	private String Password;
	
	public LoginDTO(String a, String b) {
		this.Username=a;
		this.Password=b;
	}
	
	public String getUsername() {
		return this.Username;
	}
	
	public String getPassword() {
		return this.Password;
	}
}
