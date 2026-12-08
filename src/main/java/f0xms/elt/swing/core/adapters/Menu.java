package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JMenu;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class Menu extends Prototype<JMenu> {

    public static final Map<Constants, BiConsumer<JMenu, Object>> HANDLERS = new HashMap<>();

    static {
        Component.setup(new Prototype<JMenu>(null, HANDLERS));
        HANDLERS.put(CONTENT_TEXT, Menu::setText);
    }

    public Menu(String value, Object... items) {
        super(new JMenu(value), HANDLERS);

        if (items == null) {
            throw new IllegalArgumentException("Menu items cannot be null.");
        }

        for (Object item : items) {
            if (item instanceof String) {
                getRoot().add(new javax.swing.JMenuItem((String) item));
            }
            else if (item instanceof Element) {
                Object root = ((Element) item).getRoot();

                if (!(root instanceof java.awt.Component)) {
                    throw new IllegalArgumentException("Menu elements must wrap a Swing component.");
                }

                getRoot().add((java.awt.Component) root);
            }
            else {
                throw new IllegalArgumentException(
                    "Menu items must be a String or an Element wrapping a Swing component."
                );
            }
        }
    }

    private static void setText(JMenu menu, Object value) {
        menu.setText(value == null ? "" : (String) value);
    }
}
