
package f0xms.elt.swing;

import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

public final class Spinner {

    static final Prototype<JSpinner> PROTOTYPE = new Prototype<JSpinner>();

    static {

    	PROTOTYPE.put(Style.FONT_NAME,  Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE,  Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackgroundColor);
		PROTOTYPE.put(Style.PADDING,    Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

        PROTOTYPE.put(Content.VALUE, Spinner::setValue);
    }

    private static void setValue(JSpinner spinner, Object value) {
        if (!(value instanceof Number)) {
            throw new IllegalArgumentException("Spinner value must be a number.");
        }
        spinner.setValue(value);
    }

    public static JSpinner make() {
        return new JSpinner(new SpinnerNumberModel(0, null, null, 1));
    }

}
