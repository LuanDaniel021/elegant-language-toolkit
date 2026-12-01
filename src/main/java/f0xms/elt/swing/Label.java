package f0xms.elt.swing;

import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

final class Label extends Prototype<JLabel> {

	{
		Map<Object,BiConsumer<JLabel,Object>> map = getHandlers();
		
		map.put(Content.TEXT, Label::setText);
		map.put(Content.SRC, Label::setSource);
	}

	private static void setText( JLabel jlabel, Object val ) {
		if ( val != null ) {
			jlabel.setText(val.toString());	
		}
	}

    private static void setSource(JLabel component, Object value) {
        component.setIcon(value == null ? null : new ImageIcon(value.toString()));
    }

}
