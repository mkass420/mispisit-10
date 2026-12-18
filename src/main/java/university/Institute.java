package university;

import java.util.*;

public class Institute {

	final Collection<ResearchAssociate> researchers = new LinkedHashSet<>();
	private final String name;
	private final String address;

	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public void addResearcher(ResearchAssociate researcher) {
		researchers.add(researcher);
		researcher.institutes.add(this);
	}
}
