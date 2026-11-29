package f0xms.elt.swing;

import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JButton;

final class Button extends Prototype {

	{
		Map<Object,BiConsumer<Object,Object>> map = getHandlers();
		map.put("text", Button::setText);
	}

	private static void setText( Object com, Object val ) {
		JButton jbutton = (JButton) com;
		String text = (String) val;
		jbutton.setText(text);
	}

}
