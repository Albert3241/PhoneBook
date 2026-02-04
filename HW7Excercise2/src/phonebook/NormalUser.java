package phonebook;

public class NormalUser extends User implements NormalActions {
	private int id;
	
	public NormalUser(int id, String username, String password, PhoneBookDirectory dir) {
		super(username, password, dir);
		this.id = id;
	}
	
	@Override
	public void printUserInfo() {
		
		System.out.println("NormalUser{id=" + id + ", username='" + username + "', password='" + password + "'}");
	}
	
	@Override public int addEntry(PhoneBookEntry e) { 
		return directory.addEntry(e); }
	
	@Override public int Edit(String f, String l) { 
		return directory.Edit(f, l); }
	
	@Override public void selectionSortById() { 
		directory.selectionSortById(); }
	
	@Override public int LinearSearchByPhoneNumber(String p) { 
		return directory.LinearSearchByPhoneNumber(p); }

}
