package university;

import java.util.*;

public class ResearchAssociate extends Employee {

	final Collection<Institute> institutes = new LinkedHashSet<>();
	final Collection<Participation> participations = new ArrayList<>();
	private final String fieldOfStudy;

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy, Institute institute) {
		super(ssNo, name, email);
		this.fieldOfStudy = fieldOfStudy;
		joinInstitute(institute);
	}

	public void joinInstitute(Institute institute) {
		institute.addResearcher(this);
	}

	public void assignProject(Project project, int hours) {
		for (Participation participation : participations) {
			if (participation.project == project) {
				participation.setHours(hours);
				return;
			}
		}
		participations.add(new Participation(this, project, hours));
	}

	public int getTotalProjectHours() {
		int total = 0;
		for (Participation participation : participations) {
			total += participation.getHours();
		}
		return total;
	}
}
