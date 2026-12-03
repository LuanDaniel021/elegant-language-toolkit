
package f0xms.elt.swing.domain;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Constant;
import f0xms.elt.swing.core.Domain;

import static f0xms.elt.swing.core.Constant.*;

public class Content extends Domain {

	public static final Constant
		SET         = CONTENT,
		ROOT        = CONTENT_ROOT,
		VALUE       = CONTENT_VALUE,
		TEXT        = CONTENT_TEXT,
		ITEMS       = CONTENT_ITEMS,
		SRC         = CONTENT_SRC,
		PLACEHOLDER = CONTENT_PLACEHOLDER,
		CHILD       = CONTENT_CHILD,
		CHILDREN    = CONTENT_CHILDREN,
		SELECTED    = CONTENT_SELECTED,
		MINIMUM     = CONTENT_MINIMUM,
		MAXIMUM     = CONTENT_MAXIMUM;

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
