package phonebook;

public interface AdminActions {
	int addEntry(PhoneBookEntry entry);
	int Edit(String firstNme, String lastName);
	int DeleteEntry(int id);
	void selectionSortById();
	int LinearSearchByPhoneNumber(String phone);
	PhoneBookEntry SearchbyIdBinarySearch(int id);
	
	void printUserInfo();
	void changePassword(String newPw);
	void changeUsername(String newUser);

}
