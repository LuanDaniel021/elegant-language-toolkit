
package f0xms.elt.swing;

import javax.swing.JProgressBar;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class ProgressBar {
	static final Prototype<JProgressBar> PROTOTYPE = new Prototype<JProgressBar>();

	static {

		PROTOTYPE.put(Style.FONT_NAME,  Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE,  Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackgroundColor);
		PROTOTYPE.put(Style.PADDING,    Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.MINIMUM, ProgressBar::setMinimum);
		PROTOTYPE.put(Content.MAXIMUM, ProgressBar::setMaximum);
		PROTOTYPE.put(Content.VALUE, ProgressBar::setValue);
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
