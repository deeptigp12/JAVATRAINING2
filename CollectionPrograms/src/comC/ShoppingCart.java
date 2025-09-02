//add remove calculate total

package comC;
import java.util.*;

class Item {
	
	int id;
    String name;
    double price;
    int quantity;

    Item(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Price: " + price + ", Quantity: " + quantity;
    }
}


public class ShoppingCart {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        ArrayList<Item> item = new ArrayList<Item>();

        while (true) {
            System.out.println("\n======== SHOPPING CART =======");
            System.out.println("\t1. ADD ITEM");
            System.out.println("\t2. SEARCH ITEM BY ID");
            System.out.println("\t3. REMOVE ITEM BY ID");
            System.out.println("\t4. CALCULATE TOTAL");
            System.out.println("\t5. DISPLAY ITEMS");
            System.out.println("\t6. EXIT");
            System.out.print("\tEnter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Enter Price: ");
                double price = sc.nextDouble();
                System.out.print("Enter Quantity: ");
                int quantity = sc.nextInt();


                item.add(new Item(id, name,price, quantity));
                System.out.println("✅ Item added successfully!");
            }

            else if (choice == 2) {
                System.out.print("Enter item ID to search: ");
                int searchId = sc.nextInt();
                boolean found = false;

                for (Item i : item) {
                    if (i.id == searchId) {
                        System.out.println("🔎 Item Found: " + i);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("❌ Item not found.");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter item ID to remove: ");
                int removeId = sc.nextInt();
                boolean removed = false;
                
                Iterator<Item> it = item.iterator();
                while (it.hasNext()) {
                    Item i = it.next();
                    if (i.id == removeId) {
                        it.remove();
                        System.out.println("Item removed: " + i.name);
                        removed = true;
                        break;
                    }
                }
            }
            
            else if (choice == 4) {
            	
            	double total = 0;
                for (Item i : item) {
                    total += i.price * i.quantity;
                }
                System.out.println(" Total: " + total);
            }
            
            else if (choice == 5) {
            	
            	if (item.isEmpty()) {
                    System.out.println("Cart is empty!");
                } else {
                    System.out.println("--- Items in Cart ---");
                    for (Item i : item) {
                        System.out.println(i);
                    }
                }
            	
            }
            
            else if (choice == 6) {
                System.out.println("👋 Exiting... Goodbye!");
                break;
            }

            else {
                System.out.println("⚠️ Invalid choice! Please try again.");
            }
        }
		
		

	}

}
