package f0xms.elt.swing;

import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JButton;

final class Button extends Prototype<JButton> {

	{
		Map<Object,BiConsumer<JButton,Object>> map = getHandlers();
		map.put(Content.TEXT, Button::setText);
	}

	private static void setText( JButton jbutton, Object val ) {
		String text = (String) val;
		jbutton.setText(text);
	}

}
