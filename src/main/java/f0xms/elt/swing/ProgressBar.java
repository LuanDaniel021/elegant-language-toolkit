
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JProgressBar;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class ProgressBar extends Element implements f0xms.elt.core.Adapter
{
	static final Prototype<JProgressBar> PROTOTYPE = new Prototype<JProgressBar>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.TEXT_COLOR, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackground);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.MINIMUM, ProgressBar::setMinimum);
		PROTOTYPE.put(Content.MAXIMUM, ProgressBar::setMaximum);
		PROTOTYPE.put(Content.VALUE, ProgressBar::setValue);
	}
	
	public ProgressBar(int minimum, int maximum, int value, Consumer<Element> setup) {
		super( PROTOTYPE, root -> {
			root.set(Content.MINIMUM, minimum);
			root.set(Content.MAXIMUM, maximum);
			root.set(Content.VALUE, value);
			if (setup != null) {
				setup.accept(root);
			}
		});
	}

	private static void setMinimum(JProgressBar jComponent, Object value) {
		Integer val = Toolset.asInteger(value);

		if (!(value instanceof Number)) {
			throw new IllegalArgumentException("ProgressBar Minimum must be a number.");
		}

		jComponent.setMinimum(val);
	}

	private static void setMaximum(JProgressBar jComponent, Object value) {
		Integer val = Toolset.asInteger(value);

		if (!(value instanceof Number)) {
			throw new IllegalArgumentException("ProgressBar Maximum must be a number.");
		}

		jComponent.setMaximum(val);
	}

	private static void setValue(JProgressBar jComponent, Object value) {
		Integer val = Toolset.asInteger(value);

		if (!(value instanceof Number)) {
			throw new IllegalArgumentException("ProgressBar Value must be a number.");
		}

		jComponent.setValue(val);
	}
}
