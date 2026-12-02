
package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JTextField;
import javax.swing.UIManager;

final class Input {

    public static final Prototype<PlaceholderField> PROTOTYPE = new Prototype<PlaceholderField>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.VALUE, Input::setValue);
        PROTOTYPE.put(Content.PLACEHOLDER, Input::setPlaceholder);
    }

    private static void setValue(PlaceholderField field, Object value) {
        field.setText(value == null ? "" : value.toString());
    }

    private static void setPlaceholder(PlaceholderField field, Object value) {
        field.setPlaceholder(value == null ? null : value.toString());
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
                    || !getText().isEmpty() || isFocusOwner()) {
                return;
            }

            Graphics copy = graphics.create();
            Color inactive = UIManager.getColor("TextField.inactiveForeground");
            copy.setColor(inactive == null ? Color.GRAY : inactive);
            copy.setFont(getFont());
            copy.drawString(placeholder, getInsets().left,
                    (getHeight() - copy.getFontMetrics().getHeight()) / 2
                            + copy.getFontMetrics().getAscent());
            copy.dispose();
        }
    }

}
