package phonebook;

public class PhoneBookEntry {
	
	private int id;
	private String firstName;
	private String lastName;
	private String email;
	private String zipCode;
	private String phoneNumber;
	
	public PhoneBookEntry() {
		
		this.id = -1;
		this.firstName = "";
		this.lastName = "";
		this.email = "";
		this.zipCode = "";
		this.phoneNumber = "";
	}
	
	public PhoneBookEntry(int id, String firstName, String lastName, String email, String zipCode, String phoneNumber) {
		
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.zipCode = zipCode;
		this.phoneNumber = phoneNumber;
	}
	
	public PhoneBookEntry(String firstName, String phoneNumber) {
		
		this();
		this.firstName = firstName;
		this.phoneNumber = phoneNumber;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	public void printBookEntry() {
		
		System.out.println(
				"PhoneBookEntry{" +
				"id=" + id + 
				", firstName='" + firstName + '\'' + 
				", lastName='" + lastName + '\'' +
				", email='" + email + '\'' +
				", zipCode='" + zipCode + '\'' +
				", phoneNumber='" + phoneNumber + '\'' +
				'}'
		);
	}
	
}
