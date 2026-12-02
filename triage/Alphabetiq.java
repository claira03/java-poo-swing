package triage;

import java.util.Comparator;

public class Alphabetiq implements Comparator<String> {
	@Override
	public int compare(String a, String b) {
		return a.compareToIgnoreCase(b);
	}
}
