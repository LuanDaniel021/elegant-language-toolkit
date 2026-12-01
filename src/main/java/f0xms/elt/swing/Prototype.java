package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;\nimport javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

abstract class Prototype<T> implements f0xms.elt.core.Prototype
{
	private final Map<Object, BiConsumer<T,Object>> handlers = new HashMap<>();

	@SuppressWarnings("unchecked")
	Prototype() {
		Map<Object, BiConsumer<T, Object>> map = handlers;

		map.put(Style.FONT_SIZE, (component, value) -> {
			JComponent target = (JComponent) component;
			Font font = target.getFont();
			if (font != null) {
				target.setFont(font.deriveFont(number(value).floatValue()));
			}
		});
		map.put(Style.FONT_COLOR, (component, value) ->
			((JComponent) component).setForeground(color(value)));
		map.put(Style.FOREGROUND, (component, value) ->
			((JComponent) component).setForeground(color(value)));
		map.put(Style.BACKGROUND, (component, value) -> {
			JComponent target = (JComponent) component;
			target.setBackground(color(value));
			target.setOpaque(true);
		});
		map.put(Style.FONT_STYLE, (component, value) -> {
			JComponent target = (JComponent) component;
			Font font = target.getFont();
			if (font != null) {
				String style = String.valueOf(value).toLowerCase();
				int fontStyle = style.equals("bold") ? Font.BOLD
					: style.equals("italic") ? Font.ITALIC
					: style.equals("bold-italic") ? Font.BOLD | Font.ITALIC
					: Font.PLAIN;
				target.setFont(font.deriveFont(fontStyle));
			}
		});
		map.put(Style.font_name, (component, value) -> {
			JComponent target = (JComponent) component;
			Font font = target.getFont();
			if (font != null) {
				target.setFont(new Font(String.valueOf(value), font.getStyle(), font.getSize()));
			}
		});
		map.put(Style.PADDING, (component, value) -> {
			int padding = number(value).intValue();
			((JComponent) component).setBorder(
				BorderFactory.createEmptyBorder(padding, padding, padding, padding));
		});
		map.put(Style.BORDER, (component, value) -> {
			JComponent target = (JComponent) component;
			target.setBorder(value == null ? null
				: BorderFactory.createLineBorder(color(value)));
		});
		map.put(Style.TEXT_ALIGN, (component, value) -> {
			String align = String.valueOf(value).toLowerCase();
			int constant = align.equals("left") ? SwingConstants.LEFT
				: align.equals("right") ? SwingConstants.RIGHT
				: SwingConstants.CENTER;
			if (component instanceof JLabel) {
				((JLabel) component).setHorizontalAlignment(constant);
			} else if (component instanceof JTextField) {
				((JTextField) component).setHorizontalAlignment(constant);
			} else if (component instanceof AbstractButton) {
				((AbstractButton) component).setHorizontalAlignment(constant);
			}
		});
	}

	private static Number number(Object value) {
		if (value instanceof Number) return (Number) value;
		return Integer.valueOf(String.valueOf(value));
	}

	private static Color color(Object value) {
		if (value instanceof Color) return (Color) value;

		String hex = String.valueOf(value).trim();
		if (hex.matches("#[0-9a-fA-F]{3}")) {
			hex = "#" + hex.charAt(1) + hex.charAt(1)
				+ hex.charAt(2) + hex.charAt(2)
				+ hex.charAt(3) + hex.charAt(3);
		}
		return Color.decode(hex);
	}

	public boolean isAccept(Object key) {
		return handlers.containsKey(key);
	}

	public Map<Object, BiConsumer<T, Object>> getHandlers() {
		return handlers;
	}

	public void handler(JComponent component, Element element) {
		element.forEach((key, value) -> handler(component, key, value));
	}

	public void handler(JComponent component, Object key, Object value) {
		@SuppressWarnings("unchecked")
		T target = (T) component;
		BiConsumer<T, Object> handler = handlers.get(key);
		if (handler != null) {
			handler.accept(target, value);
		}
	}
}
