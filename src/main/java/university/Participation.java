package university;

public class Participation {

	final ResearchAssociate researcher;
	final Project project;
	private int hours;

	public Participation(ResearchAssociate researcher, Project project, int hours) {
		this.researcher = researcher;
		this.project = project;
		setHours(hours);
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		if (hours <= 0) {
			throw new IllegalArgumentException("Количество часов должно быть положительным");
		}
		this.hours = hours;
	}
}
