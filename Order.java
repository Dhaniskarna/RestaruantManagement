package RestaurantManagement;
import java.util.*; 
public class Order { 
	private static int count = 0; 
	private int id; 
	private Cart cart; 
	private double totalAmount; 
	private boolean paymentStatus; 
	private Delivery delivery;
public Order(Cart cart) {
this.id = ++count;
this.cart = cart;
this.totalAmount = cart.calculateTotal(); 
this.paymentStatus = false;
} 
public int getId() {
return this.id;
} 
public Delivery 	getDelivery() {
return this.delivery;
}
public void makePayment() {
	this.paymentStatus = true; 
}
public void dispatch() { 
	if (paymentStatus) { 
		delivery = new Delivery(this); 
		delivery.updateStatus(DeliveryStatus.DISPATCHED);
} else {
		System.out.println("Payment not complete!"); 
	} 
}
public void printReceipt() { 
	System.out.println("Order #" + id + ", Total: $" + totalAmount); 
}
}

