package university;

import java.util.*;

public class University {

	final Collection<Faculty> faculties = new LinkedHashSet<>();
	final Collection<Employee> employees = new ArrayList<>();
	private final String name;

	public University(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void addFaculty(Faculty faculty) {
		faculties.add(faculty);
	}

	public void registerEmployee(Employee employee) {
		if (findEmployee(employee.getSsNo()) != null) {
			throw new IllegalArgumentException("Сотрудник с таким кодом уже зарегистрирован");
		}
		employees.add(employee);
	}

	public Employee findEmployee(int ssNo) {
		for (Employee employee : employees) {
			if (employee.getSsNo() == ssNo) {
				return employee;
			}
		}
		return null;
	}

	public int getEmployeeCount() {
		return employees.size();
	}
}
