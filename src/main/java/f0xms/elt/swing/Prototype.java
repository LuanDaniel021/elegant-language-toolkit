package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JComponent;
import javax.swing.border.EmptyBorder;

abstract class Prototype implements f0xms.elt.core.Prototype {
    private final Map<Object, BiConsumer<Object, Object>> handlers = new HashMap<>();

    protected Prototype() {
        handlers.put(Style.FONT_SIZE, Prototype::fontSize);
        handlers.put(Style.FONT_COLOR, Prototype::fontColor);
        handlers.put(Style.FONT_STYLE, Prototype::fontStyle);
        handlers.put(Style.BACKGROUND_COLOR, Prototype::backgroundColor);
        handlers.put(Style.PADDING, Prototype::padding);
    }

    @Override
    public boolean accept(Object key) {
        return handlers.containsKey(key);
    }

    @Override
    public Map<Object, BiConsumer<Object, Object>> getHandlers() {
        return handlers;
    }

    private static void fontSize(Object component, Object value) {
        if (value == null) return;
        float size = Float.parseFloat(value.toString());
        if (size <= 0) throw new IllegalArgumentException("Font size must be positive.");
        JComponent c = (JComponent) component;
        c.setFont(c.getFont().deriveFont(size));
    }

    private static void fontColor(Object component, Object value) {
        if (value != null) ((JComponent) component).setForeground(parseColor(value));
    }

    private static void fontStyle(Object component, Object value) {
        if (value == null) return;
        String style = value.toString().toLowerCase();
        int flags = Font.PLAIN;
        if (style.contains("bold")) flags |= Font.BOLD;
        if (style.contains("italic")) flags |= Font.ITALIC;
        JComponent c = (JComponent) component;
        c.setFont(c.getFont().deriveFont(flags));
    }

    private static void backgroundColor(Object component, Object value) {
        if (value == null) return;
        JComponent c = (JComponent) component;
        c.setBackground(parseColor(value));
        c.setOpaque(true);
    }

    private static void padding(Object component, Object value) {
        if (value == null) return;
        int p = Integer.parseInt(value.toString());
        if (p < 0) throw new IllegalArgumentException("Padding cannot be negative.");
        ((JComponent) component).setBorder(new EmptyBorder(p, p, p, p));
    }

    private static Color parseColor(Object value) {
        String color = value.toString().trim();
        if (color.matches("#[0-9a-fA-F]{3}")) {
            String r = color.substring(1, 2);
            String g = color.substring(2, 3);
            String b = color.substring(3, 4);
            color = "#" + r + r + g + g + b + b;
        }
        if (color.matches("#[0-9a-fA-F]{6}")) return Color.decode(color);
        switch (color.toLowerCase()) {
            case "black": return Color.BLACK;
            case "white": return Color.WHITE;
            case "red": return Color.RED;
            case "green": return Color.GREEN;
            case "blue": return Color.BLUE;
            case "gray":
            case "grey": return Color.GRAY;
            case "yellow": return Color.YELLOW;
            case "orange": return Color.ORANGE;
            case "cyan": return Color.CYAN;
            case "magenta": return Color.MAGENTA;
            default: throw new IllegalArgumentException("Unsupported color: " + color);
        }
    }
}
