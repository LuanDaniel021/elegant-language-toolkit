
package f0xms.elt.swing;

import javax.swing.JComponent;
import javax.swing.JFrame;

class Frame {

	public static final Prototype<JFrame> PROTOTYPE = new Prototype<>();

	static {
		PROTOTYPE.put(Content.ROOT, Frame::setRoot);
	}

	public static void setRoot( Object frame, Object obj )
	{
		JFrame jFrame = (JFrame) frame;

		Element element = (Element) obj;
		
		Target target = element.getTarget();
		
		Object comp = target.getRoot();

		Toolset.jFrameSetContentPane(jFrame, (JComponent) comp);
	}

}
