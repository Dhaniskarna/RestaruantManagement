package RestaurantManagement;
import java.util.*; 
public class Customer { 
	private int id; 
	private String name;
public Customer(int id, String name) {
this.id = id;
this.name = name;
}
// Getters
public int getId() {
return id;
}
public String getName() {
return name;
}
// Setters (if needed) 
public void setName(String name) {
this.name = name;
}
	// Optional: Override toString for cleaner display 
	@Override 
	public String toString() { 
return "Customer{" +"id=" 
		+id +", name='" +
name+'\'' + '}';
	} 
}
