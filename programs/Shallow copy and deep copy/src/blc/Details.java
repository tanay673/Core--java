package blc;

public class Details {
	
	private int id;
	private int age;
	private Address address;
	
	
	
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	

	public Details(int id , int age , Address address) {
		this.id = id;
		this.age = age;
		this.address = address;
	}
	
	public Details (Details d) {
		this.id = d.getId();
		this.age = d.getAge();
		this.address = new Address(d.getAddress().getAddr());//deep copy
		// this.address = d.getAddress(); // shallow copy
	}


	@Override
	public String toString() {
		return "Details [id=" + id + ", age=" + age + ", address=" + address + "]";
	}
	
	
	
}
