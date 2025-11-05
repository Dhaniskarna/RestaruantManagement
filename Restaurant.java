package RestaurantManagement;
import java.util.ArrayList; 
import java.util.List;
public class Restaurant { 
		private int id; 
	private String name;
private List<MenuItem> menuItems;
public Restaurant(int id, String name) {
this.id = id;
this.name = name;
	this.menuItems = new ArrayList<>(); 
}
public String getName() {
return this.name;
}
public void addMenuItem(MenuItem item) {
menuItems.add(item);
}
public List<MenuItem> getMenuItems() {
return menuItems;
}
}
