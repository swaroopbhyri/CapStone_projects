package pass_value_reference;

public class user_pass {
	public static void changepassword(String password) {
		password="NewPassword";
	}
	void username(String username) {
		
	}
	public static void main(String[] args) {
		String password="oldPassword";
		changepassword(password);//czall by reference
		System.out.println("Password method="+password);
	}
}
