package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_TOOLTIP_TEXT;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_BOUNDS;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_MAXIMUM_SIZE;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_MINIMUM_SIZE;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_PREFERRED_SIZE;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_SIZE;
import static f0xms.elt.swing.core.constants.Element.ELEMENT_NAME;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_ALIGNMENT_X;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_ALIGNMENT_Y;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_MANAGER;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_LOCATION;
import static f0xms.elt.swing.core.constants.State.STATE_AUTOSCROLLS;
import static f0xms.elt.swing.core.constants.State.STATE_DOUBLE_BUFFERED;
import static f0xms.elt.swing.core.constants.State.STATE_ENABLED;
import static f0xms.elt.swing.core.constants.State.STATE_FOCUSABLE;
import static f0xms.elt.swing.core.constants.State.STATE_OPAQUE;
import static f0xms.elt.swing.core.constants.State.STATE_VISIBLE;
import static f0xms.elt.swing.core.constants.Style.STYLE_BACKGROUND;
import static f0xms.elt.swing.core.constants.Style.STYLE_BORDER;
import static f0xms.elt.swing.core.constants.Style.STYLE_CURSOR;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_NAME;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_SIZE;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_STYLE;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_WEIGHT;
import static f0xms.elt.swing.core.constants.Style.STYLE_FOREGROUND;

import java.awt.Dimension;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;

import javax.swing.JComponent;

import f0xms.elt.swing.core.Fonts;
import f0xms.elt.swing.core.SwingStyles;
import f0xms.elt.swing.core.Prototype;

public class Component {

    public static <T extends JComponent> Prototype<T> setup(Prototype<T> prototype) {
        prototype.put(ELEMENT_NAME, Component::jComponentSetName);

        prototype.put(STATE_ENABLED, Component::jComponentSetEnabled);
        prototype.put(STATE_VISIBLE, Component::jComponentSetVisible);
        prototype.put(STATE_FOCUSABLE, Component::jComponentSetFocusable);
        prototype.put(STATE_OPAQUE, Component::jComponentSetOpaque);
        prototype.put(STATE_DOUBLE_BUFFERED, Component::jComponentSetDoubleBuffered);
        prototype.put(STATE_AUTOSCROLLS, Component::jComponentSetAutoscrolls);

        prototype.put(STYLE_FOREGROUND, Component::jComponentSetFreground);
        prototype.put(STYLE_BACKGROUND, Component::jComponentSetBackground);
        prototype.put(STYLE_FONT, Component::jComponentSetFont);
        prototype.put(STYLE_FONT_WEIGHT, Component::jComponentSetFontWeight);
        prototype.put(STYLE_FONT_STYLE, Component::jComponentSetFontStyle);
        prototype.put(STYLE_FONT_SIZE, Component::jComponentSetFontSize);
        prototype.put(STYLE_FONT_NAME, Component::jComponentSetFontName);
        prototype.put(STYLE_BORDER, Component::jComponentSetBorder);
        prototype.put(STYLE_CURSOR, Component::jComponentSetCursor);

        prototype.put(DIMENSION_BOUNDS, Component::jComponentSetBounds);
        prototype.put(LAYOUT_LOCATION, Component::jComponentSetLocation);
        prototype.put(DIMENSION_SIZE, Component::jComponentSetSize);
        prototype.put(DIMENSION_PREFERRED_SIZE, Component::jComponentSetPreferedSize);
        prototype.put(DIMENSION_MAXIMUM_SIZE, Component::jComponentSetMaximunSize);
        prototype.put(DIMENSION_MINIMUM_SIZE, Component::jComponentSetMinimunSize);

        prototype.put(CONTENT_TOOLTIP_TEXT, Component::jComponentSetTooltipText);

        prototype.put(LAYOUT_ALIGNMENT_X, Component::jComponentSetAlignmentX);
        prototype.put(LAYOUT_ALIGNMENT_Y, Component::jComponentSetAlignmentY);
        prototype.put(LAYOUT_MANAGER, Component::jComponentSetLayout);

        return prototype;
    }

    public static void jComponentSetName(JComponent component, Object value) {
        component.setName((String) value);
    }

    public static void jComponentSetEnabled(JComponent component, Object value) {
        component.setEnabled(value == null || (Boolean) value);
    }

    public static void jComponentSetVisible(JComponent component, Object value) {
        component.setVisible(value == null || (Boolean) value);
    }

    public static void jComponentSetFocusable(JComponent component, Object value) {
        component.setFocusable(value == null || (Boolean) value);
    }

    public static void jComponentSetOpaque(JComponent component, Object value) {
        component.setOpaque(value != null && (Boolean) value);
    }

    public static void jComponentSetDoubleBuffered(JComponent component, Object value) {
        component.setDoubleBuffered(value == null || (Boolean) value);
    }

    public static void jComponentSetAutoscrolls(JComponent component, Object value) {
        component.setAutoscrolls(value != null && (Boolean) value);
    }

    public static void jComponentSetFreground(JComponent component, Object value) {
        SwingStyles.setForeground(component, value);
    }

    public static void jComponentSetBackground(JComponent component, Object value) {
        SwingStyles.setBackground(component, value);
    }

    public static void jComponentSetFont(JComponent component, Object value) {
        Fonts.setFont(component, value);
    }

    public static void jComponentSetBorder(JComponent component, Object value) {
        SwingStyles.setBorder(component, value);
    }

    public static void jComponentSetCursor(JComponent component, Object value) {
        SwingStyles.setCursor(component, value);
    }

    public static void jComponentSetBounds(JComponent component, Object value) {
        component.setBounds(value == null ? new Rectangle() : (Rectangle) value);
    }

    public static void jComponentSetLocation(JComponent component, Object value) {
        component.setLocation(value == null ? new Point() : (Point) value);
    }

    public static void jComponentSetSize(JComponent component, Object value) {
        component.setSize(value == null ? new Dimension() : (Dimension) value);
    }

    public static void jComponentSetPreferedSize(JComponent component, Object value) {
        component.setPreferredSize((Dimension) value);
    }

    public static void jComponentSetMaximunSize(JComponent component, Object value) {
        component.setMaximumSize((Dimension) value);
    }

    public static void jComponentSetMinimunSize(JComponent component, Object value) {
        component.setMinimumSize((Dimension) value);
    }

    public static void jComponentSetLayout(JComponent component, Object value) {
        component.setLayout((LayoutManager) value);
    }

    public static void jComponentSetTooltipText(JComponent component, Object value) {
        component.setToolTipText((String) value);
    }

    public static void jComponentSetAlignmentX(JComponent component, Object value) {
        component.setAlignmentX(value == null ? 0.5f : (Float) value);
    }

    public static void jComponentSetAlignmentY(JComponent component, Object value) {
        component.setAlignmentY(value == null ? 0.5f : (Float) value);
    }

    static void jComponentSetFontName(JComponent component, Object value) {
        Fonts.setName(component, (String) value);
    }

    static void jComponentSetFontSize(JComponent component, Object value) {
        Fonts.setSize(component, (Float) value);
    }

    static void jComponentSetFontStyle(JComponent component, Object value) {
        Fonts.setStyle(component, (Integer) value);
    }

    static void jComponentSetFontWeight(JComponent component, Object value) {
        Fonts.setWeight(component, (Float) value);
    }
}
