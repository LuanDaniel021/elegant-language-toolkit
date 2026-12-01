package f0xms.elt.swing;

import java.awt.Container;

import javax.swing.JFrame;

class Frame extends Prototype<JFrame> {

	public Frame() {
		put(Content.ROOT, Frame::setRoot);
	}

	public static void setRoot( JFrame jframe, Object obj )
	{
		Element element = (Element) obj;
		
		Target target = element.getTarget();
		
		Object comp = target.getRoot();

		Toolset.jFrameSetRoot(jframe, (Container) comp);
	}

}
