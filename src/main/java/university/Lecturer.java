package university;

import java.util.*;

public class Lecturer extends ResearchAssociate {

	final Collection<Course> courses = new LinkedHashSet<>();

	public Lecturer(int ssNo, String name, String email, String fieldOfStudy, Institute institute) {
		super(ssNo, name, email, fieldOfStudy, institute);
	}

	public void addCourse(Course course) {
		for (Course current : courses) {
			if (current.getId() == course.getId()) {
				return;
			}
		}
		courses.add(course);
		course.lecturers.add(this);
	}

	public float getWeeklyHours() {
		float total = 0;
		for (Course course : courses) {
			total += course.getWeeklyDuration();
		}
		return total;
	}
}
