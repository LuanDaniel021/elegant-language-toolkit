package f0xms.elt.swing;

import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

final class Label extends Prototype {
    {
        Map<Object, BiConsumer<Object, Object>> map = getHandlers();
        map.put("text", Label::setText);
        map.put("src", Label::setSource);
    }

    private static void setText(Object component, Object value) {
        ((JLabel) component).setText(value == null ? "" : value.toString());
    }

    private static void setSource(Object component, Object value) {
        ((JLabel) component).setIcon(value == null ? null : new ImageIcon(value.toString()));
    }
}
