
package f0xms.elt.swing.core.adapters;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.util.function.Consumer;
import java.util.function.Supplier;

import javax.swing.JComponent;
import javax.swing.JPanel;

import f0xms.elt.core.Target;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Layout;
import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.Toolset;

public final class Panel extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JPanel> PROTOTYPE = Component.setup(new Prototype<JPanel>());

	public Panel(Class<? extends LayoutManager> manager, Consumer<Element> setup, Target... elements) {
		super(PROTOTYPE,
			panel -> {

				JPanel jPanel = (JPanel) panel.getRoot();

				Supplier<LayoutManager> supplier = Toolset.getLayoutManager(manager);

				LayoutManager layout = supplier.get();

				panel.set(Layout.MANAGER, layout);

				if (layout == null) PANEL(jPanel, elements);
				else {

					if (layout instanceof FlowLayout) {
						FlowLayout(jPanel, elements);
					}

					if (layout instanceof GridLayout) {
						GridLayout(jPanel, elements);
					}

					if (layout instanceof BorderLayout) {
						BorderLayout(jPanel, elements);
					}

				}

			},
			setup
		);
	}

	private static void BorderLayout(Container container, Target... elements) {

		for (Target element : elements) {

			if (element == null) {
				throw new IllegalArgumentException("Child elements cannot be null.");
			}

			JComponent child = (JComponent) element.getRoot();

			container.add(child, child.getClientProperty(Constants.LAYOUT_BORDER));
		}

	}

	private static void FlowLayout(Container container, Target... elements) {
		PANEL(container, elements);
	}

	private static void GridLayout(Container container, Target... elements) {

		GridLayout gl = (GridLayout) container.getLayout();

		int cols = 0;

		int rows = 0;

		for (Target element : elements) {

			if (element == null) {
				throw new IllegalArgumentException("Child elements cannot be null.");
			}

			if (element instanceof Column) {

				Column column = (Column) element;

				rows = 0;

				for (Element el : column.elements) {

					JComponent child = (JComponent) el.getRoot();

					container.add(child.getName(), child);

					rows++;

				}

				cols++;

			}

			if (cols != 0) {
				gl.setColumns(cols);
			}

			if (rows != 0) {
				gl.setRows(rows);
			}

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
