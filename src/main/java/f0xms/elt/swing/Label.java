package f0xms.elt.swing;

import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JLabel;

final class Label extends Prototype {

	{
		Map<Object,BiConsumer<Object,Object>> map = getHandlers();
		
		map.put("text", Label::setText);
	}

	private static void setText( Object com, Object val ) {
		JLabel jlabel = (JLabel) com;
		String text = (String) val;
		jlabel.setText(text);
	}

}
