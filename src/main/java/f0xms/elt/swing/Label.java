
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class Label extends Element implements f0xms.elt.core.Adapter
{

	public static final Prototype<JLabel> PROTOTYPE = new Prototype<JLabel>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.FONT_WEIGHT, Toolset::jComponentSetFontWeight);
		PROTOTYPE.put(Style.TEXT_COLOR, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackground);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.TEXT, Label::setText);
		PROTOTYPE.put(Content.SRC, Label::setIcon);
	}
	
	public Label(String value, Consumer<Element> setup) {
		super( PROTOTYPE,
			root -> {
				root.set(Style.FONT_STYLE, "PLAIN");
				root.set(Content.TEXT, value);
				if (setup != null) {
					setup.accept(root);
				}
			}
		);
	}

	private static void setText(JLabel jComponent, Object value) {
		String val = Toolset.asString(value);
		if (val != null) {
			Toolset.jLabelSetText(jComponent, val);
		}
		else {
			Toolset.jLabelSetText(jComponent, "");
		}
	}

	private static void setIcon(JLabel jComponent, Object value) {
		if (value == null) {
			jComponent.setIcon(null);
		}
		else if (value instanceof ImageIcon) {
			Toolset.jLabelSetIcon(jComponent, (ImageIcon) value);
		}
		else if (value instanceof String) {
			Toolset.jLabelSetIcon(jComponent, (String) value);
		}
		else {
			throw new IllegalArgumentException("JLabel icon must be an ImageIcon, a String path, or null.");
		}
	}

}
