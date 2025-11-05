package RestaurantManagement;
import java.util.ArrayList; 
import java.util.List;
public class Cart {
private Customer customer; 
private List<CartItem> items = new ArrayList<>();
public Cart(Customer customer) {
this.customer = customer;
}
public void addItem(MenuItem item, int quantity) { 
	if (item.isAvailable()) { 
		items.add(new CartItem(item, quantity));
} else {
	System.out.println("Item is not available");
} 
}
public double calculateTotal() {
double total = 0;
for (CartItem item : items) { 
		total += item.getTotalPrice(); 
	} 
	return total + calculateTax() + calculateFee(); 
}
private double calculateTax() { 
return 0.1 * getSubtotal(); 
}
private double calculateFee() {
return 10.0;
}
private double getSubtotal() { 
return items.stream().mapToDouble(CartItem::getTotalPrice).sum(); 
}
}


