package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.UIManager;

final class Input {
	
	public static final Prototype<JButton> PROTOTYPE = new Prototype<JButton>();

	static {
		PROTOTYPE.put(Content.VALUE, Input::setValue);
		PROTOTYPE.put(Content.PLACEHOLDER, Input::setPlaceholder);
//		PROTOTYPE.put(Content.SRC,      Toolset::jButtonSetIcon);
//		PROTOTYPE.put(Style.FONT_NAME,  Toolset::jButtonSetFontName);
//		PROTOTYPE.put(Style.FONT_SIZE,  Toolset::jButtonSetFontSize);
//		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jButtonSetFontStyle);
//		PROTOTYPE.put(Style.FONT_COLOR, Toolset::jButtonSetFontColor);
	}

	private static void setValue(Object component, Object value) {
        ((PlaceholderField) component).setText(value == null ? "" : value.toString());
    }

    private static void setPlaceholder(Object component, Object value) {
        ((PlaceholderField) component).setPlaceholder(value == null ? null : value.toString());
    }

    @SuppressWarnings("serial")
	static final class PlaceholderField extends JTextField {
        private String placeholder;

        void setPlaceholder(String value) {
            placeholder = value;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            if (placeholder == null || placeholder.isEmpty()
                    || !getText().isEmpty() || isFocusOwner()) return;

            Graphics g = graphics.create();
            g.setColor(UIManager.getColor("TextField.inactiveForeground") == null
                    ? Color.GRAY : UIManager.getColor("TextField.inactiveForeground"));
            g.setFont(getFont());
            g.drawString(placeholder, getInsets().left,
                    (getHeight() - g.getFontMetrics().getHeight()) / 2
                            + g.getFontMetrics().getAscent());
            g.dispose();
        }
    }
}
