package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Layout.LAYOUT_BORDER;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_GAP;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_GRID_COLUMNS;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_SPACING;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JComponent;
import javax.swing.JPanel;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class Panel extends Prototype<JPanel> {

	public static final Map<Constants, BiConsumer<JPanel, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JPanel>(null, HANDLERS));
		HANDLERS.put(LAYOUT_GAP, Panel::setGap);
		HANDLERS.put(LAYOUT_SPACING, Panel::setSpacing);
		HANDLERS.put(LAYOUT_GRID_COLUMNS, Panel::setGridColumns);
	}

	public Panel(LayoutManager manager, Element... elements) {
		super(new JPanel(manager), HANDLERS);

		JPanel jPanel = getRoot();

		if (manager == null) _add(jPanel, elements);
		else {
			if (manager instanceof FlowLayout) FlowLayout(jPanel, elements);
			if (manager instanceof GridLayout) GridLayout(jPanel, elements);
			if (manager instanceof GridBagLayout) GridBagLayout(jPanel, elements);
			if (manager instanceof BorderLayout) BorderLayout(jPanel, elements);
		}
	}

	private static void setGap(JPanel panel, Object value) {
		setSpacing(panel, value);
	}

	private static void setSpacing(JPanel panel, Object value) {
		int horizontal;
		int vertical;

		if (value == null) {
			horizontal = 0;
			vertical = 0;
		}
		else if (value instanceof Dimension) {
			Dimension spacing = (Dimension) value;
			horizontal = spacing.width;
			vertical = spacing.height;
		}
		else if (value instanceof Number) {
			horizontal = ((Number) value).intValue();
			vertical = horizontal;
		}
		else {
			throw new IllegalArgumentException("Layout spacing must be a number or Dimension.");
		}

		LayoutManager manager = panel.getLayout();
		if (manager instanceof FlowLayout) {
			((FlowLayout) manager).setHgap(horizontal);
			((FlowLayout) manager).setVgap(vertical);
		}
		else if (manager instanceof GridLayout) {
			((GridLayout) manager).setHgap(horizontal);
			((GridLayout) manager).setVgap(vertical);
		}
		else if (manager instanceof BorderLayout) {
			((BorderLayout) manager).setHgap(horizontal);
			((BorderLayout) manager).setVgap(vertical);
		}
		else {
			throw new IllegalStateException("Spacing is not supported by this layout manager.");
		}
		panel.revalidate();
	}

	private static void setGridColumns(JPanel panel, Object value) {
		if (!(panel.getLayout() instanceof GridLayout)) {
			throw new IllegalStateException("Grid columns can only be configured on a GridLayout panel.");
		}
		int columns = value == null ? 1 : ((Number) value).intValue();
		if (columns < 0) throw new IllegalArgumentException("Grid columns cannot be negative.");
		((GridLayout) panel.getLayout()).setColumns(columns);
		panel.revalidate();
	}

	private static void BorderLayout(Container container, Element... elements) {
		for (Element element : elements) {
			if (element == null) throw new IllegalArgumentException("Child elements cannot be null.");
			JComponent child = (JComponent) element.getRoot();
			container.add(child, child.getClientProperty(LAYOUT_BORDER));
		}
	}

	private static void FlowLayout(Container container, Element... elements) {
		_add(container, elements);
	}

	protected static void GridLayout(Container container, Element... elements) {
		GridLayout gl = (GridLayout) container.getLayout();
		List<Element[]> columns = new ArrayList<>();
		int rows = 0;
		int cols = elements.length;

		for (Element element : elements) {
			if (element == null) throw new IllegalArgumentException("Child elements cannot be null.");
			Element[] children = element instanceof Column
				? ((Column) element).elements
				: new Element[] { element };
			if (children == null) throw new IllegalArgumentException("Column elements cannot be null.");
			for (Element child : children) {
				if (child == null) throw new IllegalArgumentException("Child elements cannot be null.");
			}
			columns.add(children);
			rows = Math.max(rows, children.length);
		}

		if (cols > 0) {
			gl.setRows(rows);
			gl.setColumns(cols);
		}

		for (int row = 0; row < rows; row++) {
			for (int col = 0; col < cols; col++) {
				Element[] column = columns.get(col);
				if (row < column.length) container.add((JComponent) column[row].getRoot());
				else {
					JPanel empty = new JPanel();
					empty.setOpaque(false);
					container.add(empty);
				}
			}
		}
	}

	private static void GridBagLayout(Container container, Element... elements) {
		GridBagConstraints gbc = new GridBagConstraints();
		int cols = 1;
		for (Element element : elements) {
			gbc.insets = new Insets(0, 0, 0, 0);
			gbc.weightx = 0.0;
			gbc.weighty = 0.0;
			gbc.anchor = GridBagConstraints.CENTER;
			gbc.gridx = -1;
			gbc.gridy = -1;
			gbc.fill = GridBagConstraints.NONE;

			if (element instanceof Column) {
				Column column = (Column) element;
				int rows = 0;
				for (Element child : column.elements) {
					gbc.gridx = cols;
					gbc.gridy = rows++;
					container.add((JComponent) child.getRoot(), gbc);
				}
			}
			else {
				gbc.gridx = 0;
				gbc.gridy = cols;
				container.add((JComponent) element.getRoot(), gbc);
			}
			cols++;
		}
	}

	private static void _add(Container container, Element... elements) {
		for (Element element : elements) {
			if (element == null) throw new IllegalArgumentException("Child elements cannot be null.");
			if (!(element instanceof Column)) container.add((JComponent) element.getRoot());
			else _add(container, ((Column) element).elements);
		}
	}
}
