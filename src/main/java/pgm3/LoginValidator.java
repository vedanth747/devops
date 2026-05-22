package pgm3;

public class LoginValidator {
	public static String validate(String username, String password) {
		if(username == null || password == null ) {
			return "invalid";
		}
		return (username.equals("admin") && password.equals("admin123"))? "Login Successful" : "Login Failed";
	}

}