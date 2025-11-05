package RestaurantManagement;
public class Delivery {
private static int deliveryCounter = 0; 
private int id; 
private Order order; 
private DeliveryStatus status;
public Delivery(Order order) { 
	this.id = ++deliveryCounter;
this.order = order;
	this.status = DeliveryStatus.PENDING; 
}
public void updateStatus(DeliveryStatus status) {
this.status = status;
	System.out.println("Delivery status: " + status); 
}
public DeliveryStatus getStatus() {
return status;
	} 
}
