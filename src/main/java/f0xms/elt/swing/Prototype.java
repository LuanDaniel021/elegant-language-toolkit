
package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JComponent;

class Prototype<T extends JComponent> {

	private final Map<Constants, BiConsumer<T,Object>> handlers;

	public Prototype() {
		this.handlers = new HashMap<>();
		put(Style.FONT_NAME,  Toolset::jComponentSetFontName);
		put(Style.FONT_SIZE,  Toolset::jComponentSetFontSize);
		put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		put(Style.FONT_COLOR, Toolset::jComponentSetFontColor);
		put(Style.FOREGROUND, Toolset::jComponentSetFontColor);
		put(Style.BACKGROUND, Toolset::jComponentSetBackgroundColor);
		put(Style.PADDING,    Toolset::jComponentSetBorder);
		put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);
	}

	public void put( Constants key, BiConsumer<T,Object> value ) {
		if (key == null || value == null) {
            throw new IllegalArgumentException("Key and handler cannot be null.");
        }
		this.handlers.put(key, value);
	}

	public BiConsumer<T,Object> get( Constants key ) {
		return this.handlers.get(key);
	}

}
