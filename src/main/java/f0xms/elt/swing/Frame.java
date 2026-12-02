
package f0xms.elt.swing;

import java.awt.Component;
import java.awt.Container;

import javax.swing.JFrame;

class Frame {

	public static final Prototype<? extends Component> PROTOTYPE = new Prototype<>();

	static {
		PROTOTYPE.put(Content.ROOT, Frame::setRoot);
		PROTOTYPE.put(Style.FONT_NAME,  Toolset::componentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE,  Toolset::componentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::componentSetFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Toolset::componentSetFontColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::componentSetFontColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::componentSetBackgroundColor);
		PROTOTYPE.put(Style.PADDING,    Toolset::componentSetEmpty);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::componentSetTextAlign);
	}

	public static void setRoot( Object frame, Object obj )
	{
		JFrame jFrame = (JFrame) frame;

		Element element = (Element) obj;
		
		Target target = element.getTarget();
		
		Object comp = target.getRoot();

		Toolset.jFrameSetRoot(jFrame, (Container) comp);
	}

}
