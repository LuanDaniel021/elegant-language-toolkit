
package f0xms.elt.swing.core.adapters;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.awt.Point;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import javax.swing.JComponent;
import javax.swing.JPanel;

import f0xms.elt.core.Target;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Layout;
import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class Panel extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JPanel> PROTOTYPE = Component.setup(new Prototype<JPanel>());

	public Panel(LayoutManager manager, Consumer<Element> setup, Element... elements) {
		super(PROTOTYPE,
			panel -> {

				JPanel jPanel = (JPanel) panel.getRoot();

				panel.set(Layout.MANAGER, manager);

				if (manager == null) PANEL(jPanel, elements);
				else {

					if (manager instanceof FlowLayout) {
						FlowLayout(jPanel, elements);
					}

					if (manager instanceof GridLayout) {
						GridLayout(jPanel, elements);
					}

					if (manager instanceof BorderLayout) {
						BorderLayout(jPanel, elements);
					}

				}

			},
			setup
		);
	}

	private static void BorderLayout(Container container, Element... elements) {

		for (Target element : elements) {

			if (element == null) {
				throw new IllegalArgumentException("Child elements cannot be null.");
			}

			JComponent child = (JComponent) element.getRoot();

			container.add(child, child.getClientProperty(Constants.LAYOUT_BORDER));
		}

	}

	private static void FlowLayout(Container container, Element... elements) {
		PANEL(container, elements);
	}

	private static void GridLayout(Container container, Element... elements) {

		Map<Point, Element> map = new HashMap<>();

		GridLayout gl = (GridLayout) container.getLayout();

		Point dir = new Point(0, 0);

		int count = 0;

		for (Element element : elements) {

			if (element == null) {
				throw new IllegalArgumentException("Child elements cannot be null.");
			}

			if (!(element instanceof Column)) map.put(new Point(dir.y, 1), element);
			else {

				Column column = (Column) element;

				count = 1;

				for (Element el : column.elements) {

					map.put(new Point(dir.y, count), el);

					count++;

				}

				dir.x = count > dir.x ? count : dir.x;

				dir.y++;

			}

		}

		map.forEach(

			(point, element) -> {

				// ???

			}

		);

		if (dir.y != 0) {
			gl.setColumns(dir.y);
		}

		if (dir.x != 0) {
			gl.setRows(dir.x);
		}
	}

	private static void PANEL(Container container, Target... elements) {

		for (Target element : elements) {

			if (element == null) {
				throw new IllegalArgumentException("Child elements cannot be null.");
			}

			JComponent child = (JComponent) element.getRoot();

			container.add(child.getName(), child);
		}

	}

}
