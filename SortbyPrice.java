package techStoree;

import java.util.Comparator;

public abstract class SortbyPrice implements Comparator {

	public int compare(Element a, Element b) {
		return (int) Math.ceil(a.getPrixArticle()-b.getPrixArticle());
	}

}
