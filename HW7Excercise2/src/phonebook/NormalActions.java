package phonebook;

public interface NormalActions {
	
	int addEntry(PhoneBookEntry entry);
	int Edit(String firstName, String lastName);
	void selectionSortById();
	int LinearSearchByPhoneNumber(String phone);
	
	void printUserInfo();

}
