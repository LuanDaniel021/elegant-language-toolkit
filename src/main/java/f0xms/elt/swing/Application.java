package f0xms.elt.swing;

import javax.swing.JComponent;
import javax.swing.JFrame;

public interface Application {

	public void start( Element frame );
	
	public static void invoke(Window window) {
		JFrame f = new JFrame();
		
		f.setTitle( window.getTitle() );

		Object obj = window.getFrame().get( "root" );
		
		JComponent root = Engine.make( (Element) obj );

		if ( root != null )
		{
			f.add( root );
		}

		f.setVisible( window.isVisible() );

	}

}
