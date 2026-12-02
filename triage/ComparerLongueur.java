package triage;

import java.util.Comparator;

public class ComparerLongueur implements Comparator<String> {
	@Override
	public int compare(String a, String b) {
		return a.length() - b.length();
	}

}
