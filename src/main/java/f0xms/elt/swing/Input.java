package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.text.JTextComponent;

final class Input extends Prototype<JTextComponent> {
	
	{
        Map<Object, BiConsumer<JTextComponent, Object>> map = getHandlers();
        map.put(Content.VALUE, Input::setValue);
        map.put(Content.PLACEHOLDER, Input::setPlaceholder);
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
