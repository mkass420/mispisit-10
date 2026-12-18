package university;

import java.time.LocalDate;

public class Project {

	private final String name;
	private final LocalDate start;
	private final LocalDate end;

	public Project(String name, LocalDate start, LocalDate end) {
		if (end.isBefore(start)) {
			throw new IllegalArgumentException("Дата окончания раньше даты начала");
		}
		this.name = name;
		this.start = start;
		this.end = end;
	}

	public String getName() {
		return name;
	}

	public boolean isActive(LocalDate date) {
		return !date.isBefore(start) && !date.isAfter(end);
	}
}
