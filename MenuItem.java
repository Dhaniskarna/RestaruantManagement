package RestaurantManagement;
import java.util.*; 
public class MenuItem { 
	private int id; 
	private String name; 
	private double price; 
	private boolean available; 
	private int stock;
public MenuItem(int id, String name, double price, boolean available, int
stock) { 
	this.id = id;
this.name = name;
this.price = price;
this.available = available; 
this.stock = stock;
} 
public int getId() {
return this.id;
	} 
public String getName() {
return this.name;
	} 
public double getPrice() {
return this.price;
}
public boolean isAvailable() {
	return available && stock > 0;
	}
		public void reduceStock(int quantity) { 
			if (stock >= quantity) { 
					stock -= quantity; 
				} 
		} 
	}


