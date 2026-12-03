
package f0xms.elt.swing;

public class Content extends Domain {

	public static final Constant
		SET         = Constant.CONTENT,
		ROOT        = Constant.CONTENT_ROOT,
		VALUE       = Constant.CONTENT_VALUE,
		TEXT        = Constant.CONTENT_TEXT,
		ITEMS       = Constant.CONTENT_ITEMS,
		SRC         = Constant.CONTENT_SRC,
		PLACEHOLDER = Constant.CONTENT_PLACEHOLDER,
		CHILD       = Constant.CONTENT_CHILD,
		CHILDREN    = Constant.CONTENT_CHILDREN,
		SELECTED    = Constant.CONTENT_SELECTED,
		MINIMUM     = Constant.CONTENT_MINIMUM,
		MAXIMUM     = Constant.CONTENT_MAXIMUM;

	public static final Constant[]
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
