package phonebook;

public class User {
	
	protected String username;
	protected String password;
	protected PhoneBookDirectory directory;
	
	public User(String username, String password, PhoneBookDirectory directory) {
		
		this.username = username;
		this.password = password;
		this.directory = directory;
		
	}
	
	public void printUserInfo() {
		
		System.out.println("User{username='" + username + "', password='" + password + "'}");
		
	}
	
	public void changePassord(String newPw) { 
		this.password = newPw; }
	public void changeUsername(String newUser) { 
		this.username = newUser; }
	
	public String getUsername() { 
		return username; }
	public String getPassword() { 
		return password; }
	public PhoneBookDirectory getDirectory() { 
		return directory; }

}
