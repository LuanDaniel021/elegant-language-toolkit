
package f0xms.elt.swing.core.adapters;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.util.function.Consumer;

import javax.swing.JTextField;
import javax.swing.UIManager;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Style;
import f0xms.elt.swing.core.Prototype;

public final class Input extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<PlaceholderField> PROTOTYPE = new Prototype<PlaceholderField>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Style.TEXT_ALIGN, Input::jTextFieldtSetTextAlign);

		PROTOTYPE.put(Content.PLACEHOLDER, Input::setPlaceholder);

		PROTOTYPE.put(Content.TEXT, Input::setText);
	}

	public Input(Object value, Consumer<Element> setup) {
		super(PROTOTYPE,
			root -> {
				root.set(Style.FONT_STYLE, Font.PLAIN);
				root.set(Content.TEXT, value);
				root.set(Content.PLACEHOLDER, null);
			}, setup
		);

	}

	private static void setText(PlaceholderField jComponent, Object value) {
		jComponent.setText((String) value);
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

	private static void jTextFieldtSetTextAlign(JTextField jComponent, Object value) {
		jComponent.setHorizontalAlignment((Integer) value);
	}

}
