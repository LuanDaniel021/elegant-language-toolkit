
package f0xms.elt.swing.core.adapters;

import javax.swing.JComponent;
import javax.swing.JFrame;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class Frame extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JFrame> PROTOTYPE = new Prototype<>();

	static {
		PROTOTYPE.put(Content.ROOT, Frame::setRoot);
	}

	public Frame() {
		super(PROTOTYPE);
	}

	public static void setRoot(Object frame, Object obj) {
		JFrame jFrame = (JFrame) frame;

		Element element = (Element) obj;

		Object comp = element.getRoot();

		jFrame.setContentPane((JComponent) comp);
	}

}
