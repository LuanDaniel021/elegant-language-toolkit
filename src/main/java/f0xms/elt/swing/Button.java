package f0xms.elt.swing;

import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.ImageIcon;
import javax.swing.JButton;

final class Button extends Prototype {
    {
        Map<Object, BiConsumer<Object, Object>> map = getHandlers();
        map.put("text", Button::setText);
        map.put("src", Button::setSource);
    }

    private static void setText(Object component, Object value) {
        ((JButton) component).setText(value == null ? "" : value.toString());
    }

    private static void setSource(Object component, Object value) {
        ((JButton) component).setIcon(value == null ? null : new ImageIcon(value.toString()));
    }
}
