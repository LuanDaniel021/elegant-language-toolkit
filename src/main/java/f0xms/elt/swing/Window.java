package f0xms.elt.swing;

import static f0xms.elt.swing.Factory.Frame;

import java.util.function.Supplier;

public class Window {

	private final Element frame;

	private String title = "888";
	
	private boolean visible = false;

	public Window(Element frame) {
		this.frame = frame;
	}

	public static Window to( Supplier<Application> supplier )
	{
		Window window = new Window( Frame() );

		Application app = supplier.get();

		Element frame = window.getFrame(); 

		app.start( frame );

		return window;
	}

	public Window title(String value) {
		this.setTitle(value);
		return this;
	}
	
	public Window show( boolean value ) {
		this.setVisible(value);
		return this;
	}

	public Window show() {
		return show( true );
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public boolean isVisible() {
		return visible;
	}

	public void setVisible(boolean show) {
		this.visible = show;
	}

	public Element getFrame() {
		return frame;
	}

}
