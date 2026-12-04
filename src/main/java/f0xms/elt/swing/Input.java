
package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Graphics;
import java.util.function.Consumer;

import javax.swing.JTextField;
import javax.swing.UIManager;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

public final class Input extends Element implements f0xms.elt.core.Adapter
{

	public static final Prototype<PlaceholderField> PROTOTYPE = new Prototype<PlaceholderField>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.TEXT_COLOR, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackground);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.TEXT, Input::setText);
		PROTOTYPE.put(Content.PLACEHOLDER, Input::setPlaceholder);
	}
	
	public Input( Object value, Consumer<Element> setup ) {
		super( PROTOTYPE,
			root -> {
				root.set(Style.FONT_STYLE, "PLAIN");
				root.set(Content.TEXT, value);
				root.set(Content.PLACEHOLDER, null);
				if (setup != null) {
					setup.accept(root);
				}
			}
		);
		
		
	}

	private static void setText(PlaceholderField jComponent, Object value) {
		String val = Toolset.asString(value);
		if (val != null) {
			Toolset.jTextFieldSetText(jComponent, val);
		}
		else {
			Toolset.jTextFieldSetText(jComponent, "");
		}
	}

	private static void setPlaceholder(PlaceholderField field, Object value) {
		field.setPlaceholder(value == null ? null : value.toString());
	}

	@SuppressWarnings("serial")
	public static final class PlaceholderField extends JTextField {
		private String placeholder;

		void setPlaceholder(String value) {
			placeholder = value;
			repaint();
		}

		@Override
		protected void paintComponent(Graphics graphics) {
			super.paintComponent(graphics);

			if (placeholder == null || placeholder.isEmpty() || !getText().isEmpty() || isFocusOwner()) {
				return;
			}

			Graphics copy = graphics.create();
			Color inactive = UIManager.getColor("TextField.inactiveForeground");
			copy.setColor(inactive == null ? Color.GRAY : inactive);
			copy.setFont(getFont());
			copy.drawString(placeholder, getInsets().left,
				(getHeight() - copy.getFontMetrics().getHeight()) / 2 + copy.getFontMetrics().getAscent());
			copy.dispose();
		}
	}

}
