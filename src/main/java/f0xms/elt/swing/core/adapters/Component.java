
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.Constants.CONTENT_TOOLTIP_TEXT;
import static f0xms.elt.swing.core.Constants.DIMENSION_BOUNDS;
import static f0xms.elt.swing.core.Constants.DIMENSION_LOCATION;
import static f0xms.elt.swing.core.Constants.DIMENSION_MAXIMUM_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSION_MINIMUM_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSION_PREFERRED_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSION_SIZE;
import static f0xms.elt.swing.core.Constants.ELEMENT_NAME;
import static f0xms.elt.swing.core.Constants.LAYOUT_ALIGNMENT_X;
import static f0xms.elt.swing.core.Constants.LAYOUT_ALIGNMENT_Y;
import static f0xms.elt.swing.core.Constants.LAYOUT_MANAGER;
import static f0xms.elt.swing.core.Constants.STATE_AUTOSCROLLS;
import static f0xms.elt.swing.core.Constants.STATE_DOUBLE_BUFFERED;
import static f0xms.elt.swing.core.Constants.STATE_ENABLED;
import static f0xms.elt.swing.core.Constants.STATE_FOCUSABLE;
import static f0xms.elt.swing.core.Constants.STATE_OPAQUE;
import static f0xms.elt.swing.core.Constants.STATE_VISIBLE;
import static f0xms.elt.swing.core.Constants.STYLE_BACKGROUND;
import static f0xms.elt.swing.core.Constants.STYLE_BORDER;
import static f0xms.elt.swing.core.Constants.STYLE_CURSOR;
import static f0xms.elt.swing.core.Constants.STYLE_FONT;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_NAME;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_SIZE;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_STYLE;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_WEIGHT;
import static f0xms.elt.swing.core.Constants.STYLE_FOREGROUND;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JComponent;
import javax.swing.border.Border;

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
		prototype.put(DIMENSION_LOCATION, Component::jComponentSetLocation);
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

	public static void jComponentSetName(JComponent jComponent, Object value) {
		jComponent.setName((String) value);
	}

	public static void jComponentSetEnabled(JComponent jComponent, Object value) {
		jComponent.setEnabled((Boolean) value);
	}

	public static void jComponentSetVisible(JComponent jComponent, Object value) {
		jComponent.setVisible((Boolean) value);
	}

	public static void jComponentSetFocusable(JComponent jComponent, Object value) {
		jComponent.setFocusable((Boolean) value);
	}

	public static void jComponentSetOpaque(JComponent jComponent, Object value) {
		jComponent.setOpaque((Boolean) value);
	}

	public static void jComponentSetDoubleBuffered(JComponent jComponent, Object value) {
		jComponent.setDoubleBuffered((Boolean) value);
	}

	public static void jComponentSetAutoscrolls(JComponent jComponent, Object value) {
		jComponent.setAutoscrolls((Boolean) value);
	}

	public static void jComponentSetFreground(JComponent jComponent, Object value) {
		jComponent.setForeground((Color) value);
	}

	public static void jComponentSetBackground(JComponent jComponent, Object value) {
		jComponent.setBackground((Color) value);
	}

	public static void jComponentSetFont(JComponent jComponent, Object value) {
		jComponent.setFont((Font) value);
	}

	public static void jComponentSetBorder(JComponent jComponent, Object value) {
		jComponent.setBorder((Border) value);
	}

	public static void jComponentSetCursor(JComponent jComponent, Object value) {
		jComponent.setCursor((Cursor) value);
	}

	public static void jComponentSetBounds(JComponent jComponent, Object value) {
		jComponent.setBounds((Rectangle) value);
	}

	public static void jComponentSetLocation(JComponent jComponent, Object value) {
		jComponent.setLocation((Point) value);
	}

	public static void jComponentSetSize(JComponent jComponent, Object value) {
		jComponent.setSize((Dimension) value);
	}

	public static void jComponentSetPreferedSize(JComponent jComponent, Object value) {
		jComponent.setPreferredSize((Dimension) value);
	}

	public static void jComponentSetMaximunSize(JComponent jComponent, Object value) {
		jComponent.setMaximumSize((Dimension) value);
	}

	public static void jComponentSetMinimunSize(JComponent jComponent, Object value) {
		jComponent.setMinimumSize((Dimension) value);
	}

	public static void jComponentSetLayout(JComponent jComponent, Object value) {
		jComponent.setLayout((LayoutManager) value);
	}

	public static void jComponentSetTooltipText(JComponent jComponent, Object value) {
		jComponent.setToolTipText((String) value);
	}

	public static void jComponentSetAlignmentX(JComponent jComponent, Object value) {
		jComponent.setAlignmentX((Float) value);
	}

	public static void jComponentSetAlignmentY(JComponent jComponent, Object value) {
		jComponent.setAlignmentY((Float) value);
	}

	static void jComponentSetFontName(JComponent jComponent, Object value) {
		java.awt.Font current = jComponent.getFont();

		String name = (String) value;

		int style = current.getStyle();

		int size = current.getSize();

		java.awt.Font font = new java.awt.Font(name, style, size);

		Component.jComponentSetFont(jComponent, font);
	}

	static void jComponentSetFontSize(JComponent jComponent, Object value) {
		Component.jComponentSetFont(jComponent, jComponent.getFont().deriveFont((Float) value));
	}

	static void jComponentSetFontStyle(JComponent jComponent, Object value) {
		Component.jComponentSetFont(jComponent, jComponent.getFont().deriveFont((Integer) value));
	}

	static void jComponentSetFontWeight(JComponent jComponent, Object value) {
		Map<TextAttribute, Float> map = new HashMap<>();
		map.put(TextAttribute.WEIGHT, (Float) value);
		Component.jComponentSetFont(jComponent, jComponent.getFont().deriveFont(map));
	}
}
