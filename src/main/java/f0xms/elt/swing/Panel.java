
package f0xms.elt.swing;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.JPanel;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class Panel extends Element implements f0xms.elt.core.Adapter
{
	public static final Prototype<JPanel> PROTOTYPE = new Prototype<JPanel>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.TEXT_COLOR, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackground);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);

		PROTOTYPE.put(Content.CHILDREN, Panel::addChildren);
	}

	public Panel(Consumer<Element> setup, Element... elements)
	{
		super( PROTOTYPE,
			root -> {
				List<Element> children = new ArrayList<Element>();

				for (Element child : elements) {
					if (child == null) {
						throw new IllegalArgumentException("Child elements cannot be null.");
					}
					children.add(child);
				}

				root.set(Content.CHILDREN, children);

				if (setup != null) {
					setup.accept(root);
				}
			}
		);
	}

	public Panel(Consumer<Element> setup) {
		this(setup, new Element[0]);
	}

	public Panel(Element... elements) {
		this(root -> {}, elements);
	}

	@SuppressWarnings("unchecked")
	private static void addChildren(JPanel panel, Object value) {
		if (value != null && !(value instanceof List<?>)) {
			throw new IllegalArgumentException("Panel children must be a List<Element>.");
		}
		Toolset.jPanelAddAll(panel, (List<Element>) value);
	}

}
