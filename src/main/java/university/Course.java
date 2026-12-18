package university;

import java.util.*;

public class Course {

	final Collection<Lecturer> lecturers = new LinkedHashSet<>();
	private final int id;
	private final String name;
	private final float weeklyDuration;

	public Course(int id, String name, float weeklyDuration) {
		this.id = id;
		this.name = name;
		this.weeklyDuration = weeklyDuration;
	}

	public int getId() {
		return id;
	}

	public float getWeeklyDuration() {
		return weeklyDuration;
	}
}
