
package f0xms.elt.swing;

import javax.swing.JComponent;
import javax.swing.JFrame;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.Target;
import f0xms.elt.swing.domain.Content;

class Frame extends Element implements f0xms.elt.core.Adapter
{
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

		Target target = element.getTarget();

		Object comp = target.getRoot();

		Toolset.jFrameSetContentPane(jFrame, (JComponent) comp);
	}

}
