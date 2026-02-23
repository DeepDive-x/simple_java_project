import java.util.*;
class Hashmap_basic
{
	static Scanner sc = new Scanner(System.in);
	public static  void main(String []args)
	{
		HashMap<String,String> phoneBook =new HashMap<>();
		phoneBook.put("Abhi","91-1234567890");
		phoneBook.put("balu","91-1133567890");
		phoneBook.put("goutham","91-1134467890");
		phoneBook.put("pranay","91-1000510005");
		
	while(true)
	{
		System.out.println("Enter name: ");
		String name=sc.next();
		
		if(phoneBook.containsKey(name))
		{
			System.out.print("Contact number is: "+phoneBook.get(name));
			break;
		}
		else System.out.println("Contact not found!");
		
	}
	}
}

/*
import java.util.*;

class PhoneBookApp {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        HashMap<String, String> phoneBook = new HashMap<>();
        // Storing keys in lowercase to make searching bulletproof
        phoneBook.put("abhi", "91-1234567890");
        phoneBook.put("balu", "91-1133567890");
        phoneBook.put("goutham", "91-1134467890");
        phoneBook.put("pranay", "91-1000510005");
        
        System.out.println("--- Welcome to PhoneBook (Type 'exit' to quit) ---");

        while (true) {
            System.out.print("\nEnter name: ");
            // .trim() removes accidental spaces, .toLowerCase() handles capitalization
            String name = sc.next().trim().toLowerCase(); 
            
            if (name.equals("exit")) {
                System.out.println("Closing phonebook...");
                break; 
            }
            
            // The O(1) Single Lookup
            String number = phoneBook.get(name);
            
            if (number != null) {
                System.out.println("Contact number is: " + number);
            } else {
                System.out.println("Contact not found!");
            }
        }
        sc.close(); // Always close your Scanner to prevent memory leaks!
    }
}
*/