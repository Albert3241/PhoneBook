package phonebook;

import java.util.Scanner;

public class PhoneBookDirectory {
private PhoneBookEntry[] entries;
private int size;                   
private static final int CAP = 6;

 public PhoneBookDirectory() {
     this.entries = new PhoneBookEntry[CAP];
     this.size = 0;
 }

 public int addEntry(PhoneBookEntry entry) {
     if (size >= entries.length) return 0;
     entries[size++] = entry;
     return 1;
 }

 public void printAll() {
     if (size == 0) {
         System.out.println("[Directory empty]");
         return;
     }
     for (int i = 0; i < size; i++) {
         entries[i].printBookEntry();
     }
 }

 public int LinearSearchByPhoneNumber(String phoneNumber) {
     for (int i = 0; i < size; i++) {
         if (phoneNumber.equals(entries[i].getPhoneNumber())) 
        	 return 1;
     }
     return 0;
 }

 public void selectionSortById() {
     for (int i = 0; i < size - 1; i++) {
         int min = i;
         for (int j = i + 1; j < size; j++) {
             if (entries[j].getId() < entries[min].getId()) min = j;
         }
         if (min != i) {
             PhoneBookEntry tmp = entries[i];
             entries[i] = entries[min];
             entries[min] = tmp;
         }
     }
 }

 public PhoneBookEntry SearchbyIdBinarySearch(int id) {
     selectionSortById();
     int lo = 0, hi = size - 1;
     while (lo <= hi) {
         int mid = (lo + hi) >>> 1; // find average, safer way
         int midId = entries[mid].getId();
         if (midId == id) return entries[mid];
         if (midId < id) lo = mid + 1; else hi = mid - 1;
     }
     return new PhoneBookEntry();
 }

 public int Edit(String firstName, String lastName) {
     int idx = indexOfName(firstName, lastName);
     if (idx == -1) {
    	 System.out.print("There is no matching name in the entry.");
    	 return 0;}

     Scanner sc = new Scanner(System.in);
     PhoneBookEntry entry = entries[idx];

     System.out.println("Editing: ");
     entry.printBookEntry();
     System.out.println("Choose field to edit: ");
     System.out.println("1) First Name  2) Last Name  3) Email  4) Zip  5) Phone  6) Id");
     int choice = safeInt(sc);

     switch (choice) {
         case 1 :
         		System.out.print("New first name: "); 
         		entry.setFirstName(sc.nextLine()); 
         		break;
         case 2 :
         		System.out.print("New last name: "); 
         		entry.setLastName(sc.nextLine()); 
         		break;
         case 3 :
         		System.out.print("New email: "); 
         		entry.setEmail(sc.nextLine());
         		break;
         case 4 : 
        	 	System.out.print("New zip: "); 
         		entry.setZipCode(sc.nextLine()); 
         		break;
         case 5 : 
        	 	System.out.print("New phone: "); 
         		entry.setPhoneNumber(sc.nextLine()); 
         		break;
         case 6 :
        	 	System.out.print("New id: "); 
         		entry.setId(safeInt(sc)); selectionSortById(); 
         		break;
         default : System.out.println("No change.");
         		break;
     }
     System.out.println("Updated:");
     entry.printBookEntry();
     return 1;
 }
 
 public int DeleteEntry(String firstName, String lastName) {
     int idx = indexOfName(firstName, lastName);
     if (idx == -1) return 0;
     
     entries[idx].setId(-1);
     entries[idx].setFirstName("");
     entries[idx].setLastName("");
     entries[idx].setEmail("");
     entries[idx].setZipCode("");
     entries[idx].setPhoneNumber("");

     entries[idx] = entries[size - 1];
     entries[size - 1] = null;
     size--;

     return 1;
     
 }

 public int DeleteEntry(int id) {
     int idx = indexOfId(id);
     if (idx == -1) return 0;
     
     entries[idx].setId(-1);
     entries[idx].setFirstName("");
     entries[idx].setLastName("");
     entries[idx].setEmail("");
     entries[idx].setZipCode("");
     entries[idx].setPhoneNumber("");

     entries[idx] = entries[size - 1];
     entries[size - 1] = null;
     size--;

     return 1;
 }

 private int indexOfId(int id) {
     for (int i = 0; i < size; i++) 
    	 if (entries[i].getId() == id) return i;
     return -1;
 }
 
 private int indexOfName(String first, String last) {
     for (int i = 0; i < size; i++) {
         if (first.equals(entries[i].getFirstName()) &&
             last.equals(entries[i].getLastName())) return i;
     }
     return -1;
 }
 
 private int safeInt(Scanner sc) {
     while (!sc.hasNextInt()) { sc.next(); 
     		System.out.print("Enter an integer: "); }
     int v = sc.nextInt(); sc.nextLine();
     return v;
 }

 public int getSize() { 
	 return size; }
}
