
package f0xms.elt.swing;

public class Content extends Domain {

	public static final Constants
		ROOT        = Constants.ROOT,
		VALUE       = Constants.VALUE,
		TEXT        = Constants.TEXT,
		ITEMS       = Constants.ITEMS,
		SRC         = Constants.SRC,
		PLACEHOLDER = Constants.PLACEHOLDER,
		CHILD       = Constants.CHILD,
		CHILDREN    = Constants.CHILDREN,
		SELECTED    = Constants.SELECTED,
		MINIMUM     = Constants.MINIMUM,
		MAXIMUM     = Constants.MAXIMUM;

	public static final Constants[]
		KEYS = {
			ROOT,
			VALUE,
			TEXT,
			ITEMS,
			SRC,
			PLACEHOLDER,
			CHILD,
			CHILDREN,
			SELECTED,
			MINIMUM,
			MAXIMUM
		};

	private Content(Element element) {
		super(element);
	}

	public static Content to(Element element) {
		return new Content(element);
	}

	public Content src(String value) {
		return handler(SRC, value);
	}

	public Content text(String value) {
		return handler(TEXT, value);
	}

	public Content placeholder(String value) {
		return handler(PLACEHOLDER, value);
	}

}
