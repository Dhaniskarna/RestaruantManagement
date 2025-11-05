package RestaurantManagement;
import java.util.*;
public class Main { 
	static Scanner sc = new Scanner(System.in);
static List<Restaurant> restaurants = new ArrayList<>();
static List<Customer> customers = new ArrayList<>(); 
static Map<Customer, Cart> carts = new HashMap<>(); 
static List<Order> orders = new ArrayList<>();
public static void main(String[] args) {
while (true) {
System.out.println("\n1. Add Restaurant\n2. Add Menu Item\n3. Create
Cart\n4. Place Order\n5. Update Delivery\n6. Display All\n7. Exit"); 
System.out.println("Choose an option:"); 
System.out.println("exit"); 
int choice = sc.nextInt();
switch (choice) { 
case 1 -> addRestaurant(); 
case 2 -> addMenuItem(); 
case 3 -> createCart();
case 4 -> placeOrder(); 
case 5 -> updateDelivery(); 
case 6 -> displayAll(); 
case 7 -> System.exit(0);
		} 
	} 
}
static void addRestaurant() {
System.out.print("Enter Restaurant Name: ");
	sc.nextLine(); 
	String name = sc.nextLine(); 
	restaurants.add(new Restaurant(restaurants.size() + 1, name)); 
}
static void addMenuItem() { 
	if (restaurants.isEmpty()) {
System.out.println("Add restaurant first.");
return;
} 
displayAllRestaurants();
System.out.print("Choose restaurant ID: ");
int id = sc.nextInt(); 
sc.nextLine();
Restaurant r = restaurants.get(id - 1); 
System.out.print("Enter item name: ");
String itemName = sc.nextLine(); 
System.out.print("Enter price: "); 
double price = sc.nextDouble();
System.out.print("Enter stock: ");
	int stock = sc.nextInt(); 
	r.addMenuItem(new MenuItem(id, itemName, price, true, stock)); 
}
static void createCart() { 
	sc.nextLine();
System.out.print("Customer name: ");
String name = sc.nextLine(); 
Customer c = new Customer(customers.size() + 1, name);
customers.add(c);
Cart cart = new Cart(c);
carts.put(c, cart);
displayAllMenus();
System.out.print("Enter Menu Item ID to add: ");
int itemId = sc.nextInt(); 
System.out.print("Enter quantity: "); 
int qty = sc.nextInt();
for (Restaurant r : restaurants) {
for (MenuItem m : r.getMenuItems()) { 
	if (m.getId() == itemId && m.isAvailable()) { 
		cart.addItem(m, qty);
return;
		} 
	} 
}
System.out.println("Item not found or unavailable.");
}
static void placeOrder() { 
	for (Customer c : carts.keySet()) {
Cart cart = carts.get(c);
Order o = new Order(cart); 
o.makePayment(); 
o.dispatch(); 
o.printReceipt();
orders.add(o);
	} 
}
static void updateDelivery() { 
	for (Order o : orders) { 
		Delivery d = o.getDelivery(); 
		System.out.println("Updating delivery for order #" + o.getId()); 
		System.out.println("Current: " + d.getStatus()); 
		d.updateStatus(DeliveryStatus.values()[d.getStatus().ordinal() + 1]); 
	} 
}
static void displayAll() { 
	displayAllRestaurants(); 
}
static void displayAllRestaurants() { 
	for (Restaurant r : restaurants) {
System.out.println("Restaurant: " + r.getName());
			for (MenuItem m : r.getMenuItems()) { 
				System.out.println("- " + m.getId() + ". " + m.getName() + " ($" + 
m.getPrice() + ") Available: " + m.isAvailable()); 
			} 
		} 
	}
static void displayAllMenus() {
for (Restaurant r : restaurants) {
			for (MenuItem m : r.getMenuItems()) { 
				System.out.println(m.getId() + ": " + m.getName() + " - $" + 
m.getPrice()); 
			} 
		} 
	} 
}


