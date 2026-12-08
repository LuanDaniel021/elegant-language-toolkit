package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JMenuItem;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class MenuItem extends Prototype<JMenuItem> {

    public static final Map<Constants, BiConsumer<JMenuItem, Object>> HANDLERS = new HashMap<>();

    static {
        Component.setup(new Prototype<JMenuItem>(null, HANDLERS));
        HANDLERS.put(CONTENT_TEXT, MenuItem::setText);
    }

    public MenuItem(String value) {
        super(new JMenuItem(value), HANDLERS);
    }

    private static void setText(JMenuItem item, Object value) {
        item.setText(value == null ? "" : (String) value);
    }
}
