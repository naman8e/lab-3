package diet;

import java.util.*;

/**
 * Represents a takeaway restaurant chain.
 * It allows managing restaurants, customers, and orders.
 */
public class Takeaway {
	private Map<String, Restaurant> restaurantMap = new TreeMap<>();
	private List<Customer> customers = new ArrayList<>();

	/**
	 * Creates a new restaurant with a given name
	 *
	 * @param restaurantName name of the restaurant
	 * @return the new restaurant
	 */
	public Restaurant addRestaurant(String restaurantName) {
		Restaurant restaurant = new Restaurant(restaurantName);
		restaurantMap.put(restaurantName, restaurant);
		return restaurant;
	}

	/**
	 * Retrieves the names of all restaurants
	 *
	 * @return collection of restaurant names
	 */
	public Collection<String> restaurants() {
		return restaurantMap.keySet();
	}

	/**
	 * Creates a new customer for the takeaway
	 * 
	 * @param firstName   first name of the customer
	 * @param lastName    last name of the customer
	 * @param email       email of the customer
	 * @param phoneNumber mobile phone number
	 *
	 * @return the object representing the newly created customer
	 */
	public Customer registerCustomer(String firstName, String lastName, String email, String phoneNumber) {
		Customer c = new Customer(firstName, lastName, email, phoneNumber);
		customers.add(c);
		return c;
	}

	/**
	 * Retrieves all registered customers
	 *
	 * @return sorted collection of customers
	 */
	public Collection<Customer> customers() {
		List<Customer> orderedCustomers = new ArrayList<>(customers);
		orderedCustomers.sort(Comparator.comparing(Customer::getLastName)
				.thenComparing(Customer::getFirstName));
		return orderedCustomers;
	}

	/**
	 * Creates a new order for the chain.
	 *
	 * @param customer       customer issuing the order
	 * @param restaurantName name of the restaurant that will take the order
	 * @param time           time of desired delivery
	 * @return order object
	 */
	public Order createOrder(Customer customer, String restaurantName, String time) {
		Restaurant restaurant = restaurantMap.get(restaurantName);
		String adjustedTime = time;

		if (!restaurant.isOpenAt(time)) {
			adjustedTime = restaurant.getNextOpeningTime(time);
		}

		Order order = new Order(customer, restaurant, adjustedTime);
		restaurant.addOrder(order);
		return order;
	}

	/**
	 * Find all restaurants that are open at a given time.
	 *
	 * @param time the time with format {@code "HH:MM"}
	 * @return the sorted collection of restaurants
	 */
	public Collection<Restaurant> openRestaurants(String time) {
		List<Restaurant> openList = new ArrayList<>();
		for (Restaurant r : restaurantMap.values()) {
			if (r.isOpenAt(time)) {
				openList.add(r);
			}
		}
		openList.sort(Comparator.comparing(Restaurant::getName));
		return openList;
	}
}