package f0xms.elt.swing.core;

import java.awt.Color;
import java.awt.Cursor;

import javax.swing.JComponent;
import javax.swing.UIManager;
import javax.swing.border.Border;

/**
 * Resolves visual component styles from the active Swing Look and Feel.
 */
public final class SwingStyles {

    private SwingStyles() {
    }

    public static Color getDefaultForeground(JComponent component) {
        return getColor(component, "foreground");
    }

    public static Color getDefaultBackground(JComponent component) {
        return getColor(component, "background");
    }

    public static Border getDefaultBorder(JComponent component) {
        String key = getDefaultsPrefix(component) + ".border";
        Border border = UIManager.getLookAndFeelDefaults().getBorder(key);

        if (border == null) {
            border = UIManager.getLookAndFeelDefaults().getBorder("Component.border");
        }

        return border;
    }

    public static void setForeground(JComponent component, Object value) {
        component.setForeground(value == null
                ? getDefaultForeground(component)
                : (Color) value);
    }

    public static void setBackground(JComponent component, Object value) {
        component.setBackground(value == null
                ? getDefaultBackground(component)
                : (Color) value);
    }

    public static void setBorder(JComponent component, Object value) {
        component.setBorder(value == null
                ? getDefaultBorder(component)
                : (Border) value);
    }

    /**
     * A null cursor restores Swing's normal inherited-cursor behavior.
     */
    public static void setCursor(JComponent component, Object value) {
        component.setCursor(value == null ? null : (Cursor) value);
    }

    private static Color getColor(JComponent component, String property) {
        String key = getDefaultsPrefix(component) + "." + property;
        Color color = UIManager.getLookAndFeelDefaults().getColor(key);

        if (color == null) {
            color = UIManager.getLookAndFeelDefaults().getColor("Component." + property);
        }

        return color;
    }

    private static String getDefaultsPrefix(JComponent component) {
        String uiClassID = component.getUIClassID();

        if (uiClassID != null && uiClassID.endsWith("UI")) {
            return uiClassID.substring(0, uiClassID.length() - 2);
        }

        return "Component";
    }
}
