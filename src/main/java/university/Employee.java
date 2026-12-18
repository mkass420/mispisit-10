package university;

public abstract class Employee {

	private final int ssNo;
	private final String name;
	private String email;

	protected Employee(int ssNo, String name, String email) {
		this.ssNo = ssNo;
		this.name = name;
		this.email = email;
	}

	public int getSsNo() {
		return ssNo;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public void updateEmail(String email) {
		this.email = email;
	}
}
