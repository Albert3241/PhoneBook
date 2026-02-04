package phonebook;

public class PhoneBookApp {

	public static void main(String[] args) {
		
		PhoneBookEntry john = new PhoneBookEntry(5, "John", "Smith", "jsmith@gamil.edu", "20037", "2023334444");
		
		PhoneBookEntry james = new PhoneBookEntry("James", "202344344");
		
		PhoneBookEntry sarah = new PhoneBookEntry();
		
		sarah.setFirstName("Sarah");
		
		john.setPhoneNumber("2025555555");
		
		john.printBookEntry();
		
		james.setZipCode(john.getZipCode());
		
		james.printBookEntry();
		sarah.printBookEntry();
	}

}
