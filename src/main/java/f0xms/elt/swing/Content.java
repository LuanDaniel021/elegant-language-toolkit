
package f0xms.elt.swing;

public class Content extends Domain {

	public static final String
		ROOT        = "root",
		VALUE       = "value",
		TEXT        = "text",
		SRC         = "src",
		PLACEHOLDER = "placeholder",
		CHILD       = "child",
		CHILDREN    = "children",
        SELECTED    = "selected",
        ITEMS       = "items",
        MINIMUM     = "minimum",
        MAXIMUM     = "maximum";

	public static final String[] KEYS = {
		TEXT,
		SRC,
		PLACEHOLDER 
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
