package university;

import java.util.*;

public class Faculty {

	Employee dean;
	final Collection<Institute> institutes = new LinkedHashSet<>();
	private final String name;

	public Faculty(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void appointDean(Employee employee) {
		dean = employee;
	}

	public void addInstitute(Institute institute) {
		institutes.add(institute);
	}
}
