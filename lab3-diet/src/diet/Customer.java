package diet;


public class Customer {
	private String name;
	private String lastName;
	private String email;
	private String phone; 

	public Customer(String firstName, String lastName, String email, String phoneNumber){
		this.name = firstName;
		this.lastName = lastName;
		this.email=email;
		this.phone=phoneNumber;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getFirstName() {
		return name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public void SetEmail(String email) {
		this.email=email;
	}
	
	public void setPhone(String phone) {
		this.phone=phone;
	}
	
	@Override
	public String toString(){
		return name + ", " + lastName;
	}
	
}
