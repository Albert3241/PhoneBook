package phonebook;

public class PhoneBookAdmin extends User implements AdminActions {
	
	private String email;
	
	public PhoneBookAdmin(String username, String password, String email, PhoneBookDirectory dir) {
		
		super(username, password, dir);
		this.email = email;
		
	}
	
	@Override
	public void printUserInfo() {
		
		System.out.println("Admin{username='" + username + "', password='" + password + "', email ='" + email + "'}");
		
	}
	
	@Override
	public void changePassword(String newPw) {
		
	    this.password = newPw;
	}
	
	@Override public int addEntry(PhoneBookEntry e) { 
		return directory.addEntry(e); }
	
	@Override public int Edit(String f, String l) { 
		return directory.Edit(f, l); }
	
	@Override public int DeleteEntry(int id) { 
		return directory.DeleteEntry(id); }
	
	public int DeleteEntry(String f, String l) { 
		return directory.DeleteEntry(f,l); }
	
	
	@Override public void selectionSortById() { 
		directory.selectionSortById(); }
	
	@Override public int LinearSearchByPhoneNumber(String p) { 
		return directory.LinearSearchByPhoneNumber(p); }
	
	@Override public PhoneBookEntry SearchbyIdBinarySearch(int id) { 
		return directory.SearchbyIdBinarySearch(id); }

	

}
