
package f0xms.elt.swing;

import f0xms.elt.core.Domain;
import f0xms.elt.core.Element;

public class Content extends Domain {

	public static final String
		VALUE       = "value",
		TEXT        = "text",
		SRC         = "src",
		PLACEHOLDER = "placeholder";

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
