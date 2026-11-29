
package f0xms.elt.swing;

import f0xms.elt.core.Domain;
import f0xms.elt.core.Element;

public class Content extends Domain {

	public static final String[] KEYS = {
		"text",
		"src",
		"placeholder"
	};
	
	private Content(Element element) {
		super(element);
	}

	public static Content to(Element element) {
		return new Content(element);
	}

	public Content src(String value) {
		return handler("src", value);
	}

	public Content text(String value) {
		return handler("text", value);
	}

	public void placeholder(String string) {
		// TODO Auto-generated method stub
	}

}
