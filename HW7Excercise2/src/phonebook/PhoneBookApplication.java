package phonebook;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class PhoneBookApplication {
	
	public static Scanner input = new Scanner(System.in);
	
	
	
	public static void main(String[] args) {
		
		PhoneBookDirectory dir = new PhoneBookDirectory();
		
		
		
		
		
		// test password
		
		boolean isAdmin = false;
		boolean isNormal = false;
		
		PhoneBookAdmin admin = null;   
		NormalUser normal   = null;  
		
		try {

		    System.out.println("=== PhoneBook Login ===");
		    System.out.print("Username: ");
		    String username = input.nextLine();

		    System.out.print("Password: ");
		    String password = input.nextLine();
		    
		    admin = readAdmin("admin.txt",username,password, dir);
			normal = readNormal("user.txt",username,password, dir);
		    
		    isAdmin  = (admin  != null);
			isNormal = (normal != null);


		    if (!isAdmin && !isNormal) {
		        System.out.println("Invalid credentials. Exiting.");
		        return;
		    }

		} catch (Exception e) {
		    System.out.println("Unexpected error or wrong type of input during login.");
		    return;
		}
		//end test password
		
		if (isAdmin) adminMenu(admin, input);
		else if (isNormal) {
			normalMenu(normal, input);
		}
		else {
		    System.out.println("Invalid credentials. Exiting.");
		}
		
	}
	
	private static void adminMenu(PhoneBookAdmin admin, Scanner input) {
		
		int choice;
		
		do {
			System.out.println("""
					\n=== Admin Menu ===
					1) Add a phone Entry
					2) Edit a phone Entry (by first & last name)
					3) Delete a phone Entry (by first & last nameA)
					4) Sort by Id
					5) Linear Search by Phone
					6) Binary Search by Id
					7) Print Directory
					8) Print Admin Info
					9) Change Password
					10) Change Username
					0) Exit""");
			choice = safeInt(input, "Choice: ");
			switch (choice) {
				
				case 1:
					admin.addEntry(promptEntry(input));
					break;
				case 2:
					admin.Edit(prompt(input, "First name: "), prompt(input, "Last name: "));
					break;
				case 3:
					
					admin.DeleteEntry(prompt(input, "First name: "), prompt(input, "Last name: "));
					break;
                case 4:
                	admin.selectionSortById(); 
                	break;
                case 5:
                	System.out.println("Found? " + admin.LinearSearchByPhoneNumber(prompt(input, "Phone: ")));
                	break;
                case 6:
                	admin.SearchbyIdBinarySearch(safeInt(input, "Id: ")).printBookEntry();
                	break;
                case 7:
                	admin.getDirectory().printAll();
                	break;
                case 8:
                	admin.printUserInfo();
                	break;
                case 9:
                	admin.changePassword(prompt(input, "New password: "));
                	break;
                case 10:
                	admin.changeUsername(prompt(input, "New username: "));
                	break;
                case 0:
                	System.out.println("Bye.");
                	break;
                default:
                	System.out.println("Invalid."); 
                	break;
			}
		} while (choice != 0);
	}
	
	private static void normalMenu(NormalUser user, Scanner input) {
		int choice;
		do {
			System.out.println("""
					\n=== Normal User Menu ===
					1) Add Entry
					2) Edit Entry (by first & last)
					3) Sort by Id
					4) Linear Search by Phone
					5) Print Directory
					6) Print User Info
					0) Exit""");
			choice = safeInt(input, "Choice: ");
			
			switch (choice) {
				case 1:
					user.addEntry(promptEntry(input));
					break;
				case 2:
					user.Edit(prompt(input, "First name: "), prompt(input, "Last name: "));
					break;
				case 3:
					user.selectionSortById();
					break;
				case 4:
					System.out.println("Found? " + user.LinearSearchByPhoneNumber(prompt(input, "Phone: ")));
					break;
				case 5 :
					user.getDirectory().printAll();
					break;
				case 6 :
					user.printUserInfo();
					break;
				case 0 :
					System.out.println("Bye. ");
					break;
				default:
					System.out.println("Invalid. ");
					break;
			}
		} while (choice != 0);
	}
	
	private static PhoneBookAdmin readAdmin(String path, String username, String password, PhoneBookDirectory dir) {
	    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
	        String line;

	        while ((line = br.readLine()) != null) {
	            String[] t = line.split(",");

	            String fileUser = t[0].trim();
	            String filePass = t[1].trim();
	            String email    = t[2].trim();

	         
	            if (username.equals(fileUser) && password.equals(filePass)) {
	                return new PhoneBookAdmin(fileUser, filePass, email, dir);
	            }
	        }
	    } catch (Exception e) {
	        System.out.println("Error reading admin file: " + e.getMessage());
	    }

	    return null;
	}

	
	private static NormalUser readNormal(String path, String username, String password, PhoneBookDirectory dir) {
	    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
	        String line;

	        while ((line = br.readLine()) != null) {

	            String[] t = line.split(",");

	            int id = Integer.parseInt(t[0].trim()); 
	            String fileUser = t[1].trim();                 
	            String filePass = t[2].trim();                 

	            
	            if (username.equals(fileUser) && password.equals(filePass)) {
	                return new NormalUser(id, fileUser, filePass, dir);
	            }
	        }

	    } catch (Exception e) {
	        System.out.println("Error reading user file: " + e.getMessage());
	    }

	    
	    return null;
	}

	
	private static PhoneBookEntry promptEntry (Scanner input) {
		System.out.println("Enter entry fields:");
		int id = safeInt(input, "Id: ");
		String first = prompt(input, "First: ");
		String last = prompt(input, "Last: ");
		String email = prompt(input, "Email: ");
		String zip = prompt(input, "Zip: ");
		String phone = prompt(input, "Phone: ");
		return new PhoneBookEntry(id, first, last, email, zip, phone);
	}
	
	private static String prompt(Scanner input, String msg) { System.out.print(msg); return input.nextLine(); }
    private static int safeInt(Scanner input, String msg) {
        System.out.print(msg);
        while (!input.hasNextInt()) { input.next(); System.out.print("Enter an integer: "); }
        int v = input.nextInt(); input.nextLine(); return v;
    }
 
}
