
package f0xms.elt.swing;

import java.util.List;

import javax.swing.JPanel;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class Panel {

	public static final Prototype<JPanel> PROTOTYPE = new Prototype<JPanel>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackgroundColor);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.CHILDREN, Panel::addChildren);
	}

	@SuppressWarnings("unchecked")
	private static void addChildren(JPanel panel, Object value) {
		if (value != null && !(value instanceof List<?>)) {
			throw new IllegalArgumentException("Panel children must be a List<Element>.");
		}
		Toolset.jPanelAddAll(panel, (List<Element>) value);
	}

}
