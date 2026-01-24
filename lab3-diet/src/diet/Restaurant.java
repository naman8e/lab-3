package diet;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import diet.Order.OrderStatus;

/**
 * Represents a restaurant class with given opening times and a set of menus.
 */
public class Restaurant {
	private String name;

	private List<Shift> shifts = new ArrayList<>();

	private Map<String, Menu> menus = new TreeMap<>();

	private List<Order> orders = new ArrayList<>();

	public Restaurant(String name) {
		this.name = name;
	}

	/**
	 * retrieves the name of the restaurant.
	 *
	 * @return name of the restaurant
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Define opening times.
	 * Accepts an array of strings (even number of elements) in the format
	 * {@code "HH:MM"},
	 * so that the closing hours follow the opening hours
	 * (e.g., for a restaurant opened from 8:15 until 14:00 and from 19:00 until
	 * 00:00,
	 * arguments would be {@code "08:15", "14:00", "19:00", "00:00"}).
	 *
	 * @param hm sequence of opening and closing times
	 */
	public void setHours(String... hm) {

		for (int i = 0; i < hm.length; i += 2) {
			Shift s = new Shift(hm[i], hm[i + 1]);
			shifts.add(s);
		}
	}

	/**
	 * Checks whether the restaurant is open at the given time.
	 *
	 * @param time time to check
	 * @return {@code true} is the restaurant is open at that time
	 */
	public boolean isOpenAt(String time) {
		boolean isOpen = false;

		Time queryTime = new Time(time);
		for (Shift s : shifts) {
			if (s.includes(queryTime)) {
				isOpen = true;
			}
		}
		return isOpen;
	}

	public String getNextOpeningTime(String time) {
		Time queryTime = new Time(time);
		Time nextOpening = null;

		for (Shift s : shifts) {
			Time opening = s.getOpeningTime();
			if (opening.compareTo(queryTime) > 0) {
				if (nextOpening == null || opening.compareTo(nextOpening) < 0) {
					nextOpening = opening;
				}
			}
		}

		if (nextOpening != null) {
			return nextOpening.toString();
		}

		if (!shifts.isEmpty()) {
			return shifts.get(0).getOpeningTime().toString();
		}

		return time;
	}

	/**
	 * Adds a menu to the list of menus offered by the restaurant
	 *
	 * @param menu the menu
	 */
	public void addMenu(Menu menu) {
		menus.put(menu.getName(), menu);
	}

	/**
	 * Gets the restaurant menu with the given name
	 *
	 * @param name name of the required menu
	 * @return menu with the given name
	 */
	public Menu getMenu(String name) {
		return menus.get(name);
	}

	public void addOrder(Order order) {
		orders.add(order);
	}

	/**
	 * Retrieve all order with a given status with all the relative details in text
	 * format.
	 *
	 * @param status the status to be matched
	 * @return textual representation of orders
	 */
	public String ordersWithStatus(OrderStatus status) {
		StringBuilder sb = new StringBuilder();

		List<Order> filteredOrders = new ArrayList<>();
		for (Order o : orders) {
			if (o.getStatus() == status) {
				filteredOrders.add(o);
			}
		}

		filteredOrders.sort(Comparator.comparing((Order o) -> o.getRestaurant().getName())
				.thenComparing(o -> o.getCustomer().getFirstName())
				.thenComparing(o -> o.getCustomer().getLastName())
				.thenComparing(Order::getDeliveryTime));

		for (Order o : filteredOrders) {
			sb.append(o.toString());
		}

		return sb.toString();
	}
}