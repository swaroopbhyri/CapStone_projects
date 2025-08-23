package pass_value_reference;
class userpass{
	String username;
	String password;
}
public class username_password {
	static void update_credentials(userpass up) {
		up.username="admin123";//object is given so op is this
		up.password="Pass@123";
	}
	
public static void main(String[] args) {
	userpass up = new userpass();
	up.username="User123";
	up.password="User@123";
	update_credentials(up);
	System.out.println(up.username);
}
}
