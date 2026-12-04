
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JButton;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class Button extends Element implements f0xms.elt.core.Adapter
{
	public static final Prototype<JButton> PROTOTYPE = new Prototype<JButton>();

	static {
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackground);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetTextColor);
		
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);
		PROTOTYPE.put(Style.TEXT_COLOR, Toolset::jComponentSetTextColor);

		PROTOTYPE.put(Style.FONT_WEIGHT, Toolset::jComponentSetFontWeight);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);

		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);
		
		PROTOTYPE.put(Style.SET, Button::setStyle);
		
		PROTOTYPE.put(Content.TEXT, Button::setText);
	}
	
	public Button(String value, Consumer<Element> setup) {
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

	private static void setText(JButton jComponent, Object value) {
		String val = Toolset.asString(value);
		if (val != null) {
			jComponent.setText(val);
		}
		else {
			jComponent.setText("");
		}
	}

	private static void setStyle(JButton jComponent, Object value) {
		String[] values = Style.valuesOf( (Style) value );
		for (int idx = 0; idx < Style.KEYS.length; idx++) {
			Constants key = Style.KEYS[idx];
			if ( PROTOTYPE.get(key) != null ) {
				String val = values[idx];
				if (val != null)
					PROTOTYPE.get(key)
						.accept(jComponent, val);
			}
		}
	}

}
