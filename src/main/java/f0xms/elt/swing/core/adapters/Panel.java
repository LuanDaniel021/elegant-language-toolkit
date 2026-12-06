
package f0xms.elt.swing.core.adapters;

import java.awt.BorderLayout;
import java.awt.Container;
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
import java.util.function.Consumer;

import javax.swing.JComponent;
import javax.swing.JPanel;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Layout;
import f0xms.elt.swing.core.Prototype;

public final class Panel extends Prototype<JPanel> {

	public static final Map<Constants, BiConsumer<JPanel, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JPanel>(null, HANDLERS));
	}

	public Panel(LayoutManager manager, Consumer<?> setup, Element... elements) {

		super(new JPanel(manager), HANDLERS);

		JPanel jPanel = getRoot();
		
		if (manager == null) _add(jPanel, elements);
		else {

			if (manager instanceof FlowLayout) {
				FlowLayout(jPanel, elements);
			}

			if (manager instanceof GridLayout) {
				GridLayout(jPanel, elements);
			}

			if (manager instanceof GridBagLayout) {
				GridBagLayout(jPanel, elements);
			}

			if (manager instanceof BorderLayout) {
				BorderLayout(jPanel, elements);
			}

		}
	}

	private static void BorderLayout(Container container, Element... elements) {

		for (Element element : elements) {

			if (element == null) {
				throw new IllegalArgumentException("Child elements cannot be null.");
			}

			JComponent child = (JComponent) element.getRoot();

			container.add(child, child.getClientProperty(Layout.BORDER));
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

			if (element == null) {
				throw new IllegalArgumentException(
					"Child elements cannot be null."
				);
			}

			Element[] children;

			if (element instanceof Column) {
				children = ((Column) element).elements;
			}
			else {
				children = new Element[] {
					element
				};
			}

			if (children == null) {
				throw new IllegalArgumentException(
					"Column elements cannot be null."
				);
			}

			for (Element child : children) {
				if (child == null) {
					throw new IllegalArgumentException(
						"Child elements cannot be null."
					);
				}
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

				if (row < column.length) {
					container.add((JComponent) column[row].getRoot());
				}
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

		for (Element e : elements) {

			// reset

			gbc.insets = new Insets(0, 0, 0, 0);
			gbc.weightx = 0.0;
			gbc.weighty = 0.0;
			gbc.anchor = 10;
			gbc.gridx = -1;
			gbc.gridy = -1;
			gbc.fill = 0;

			if (e instanceof Column) {

				Column column = (Column) e;

				int rows = 0;

				for (Element ee : column.elements) {

					gbc.gridx = cols;
					gbc.gridy = rows;

					container.add((JComponent) ee.getRoot(), gbc);

					rows++;

				}

			}

			else {

				gbc.gridx = 0;

				gbc.gridy = cols;

				container.add((JComponent) e.getRoot(), gbc);

			}

			cols++;

		}
	}

	// provisorio
	private static void _add(Container container, Element... elements) {

		for (Element element : elements) {

			if (element == null) {
				throw new IllegalArgumentException("Child elements cannot be null.");
			}

			if (!(element instanceof Column)) container.add((JComponent) element.getRoot());
			else {

				Column column = (Column) element;

				_add(container, column.elements);

			}
		}

	}

}
