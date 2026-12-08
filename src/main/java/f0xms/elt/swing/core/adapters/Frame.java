
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_ROOT;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JComponent;
import javax.swing.JFrame;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class Frame extends Prototype<JFrame> {

	public static final Map<Constants, BiConsumer<JFrame, Object>> HANDLERS = new HashMap<>();

	static {
		HANDLERS.put(CONTENT_ROOT, Frame::setRoot);
	}

	public Frame() {
		super(new JFrame(), HANDLERS);
	}

	public static void setRoot(Object frame, Object obj) {
		JFrame jFrame = (JFrame) frame;

		Element element = (Element) obj;

		Object comp = element.getRoot();

		jFrame.setContentPane((JComponent) comp);
	}

}
