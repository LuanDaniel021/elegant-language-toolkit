package f0xms.elt.swing;

import java.awt.Cursor;
import java.awt.Dimension;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public interface Application {

	public void start( Element frame );
	
	public static JFrame invoke(Window window)
	{
		if (window == null) {

			throw new IllegalArgumentException("Window cannot be null.");

		}

		Object obj = window.getFrame().get( "root" );

		Element root = (Element) obj;

		JFrame frame = new JFrame();

		SwingUtilities.invokeLater(
			() -> {

				// Identificação

	            frame.setTitle( window.getTitle() );

	            frame.setName( window.getName() );
	
	            // Dimensões

	            frame.setSize(window.getWidth(), window.getHeight());
	
	            frame.setMinimumSize(
	            	new Dimension(
	            		window.getMinWidth(),
	            		window.getMinHeight()
	            	)
	            );

	            frame.setMaximumSize(
	        		new Dimension(
	    				window.getMaxWidth(),
	            		window.getMaxHeight()
	    			)
	        	);

	            frame.setPreferredSize(
	        		new Dimension(
	    				window.getPrefWidth(),
	            		window.getPrefHeight()
					)
	    		);
	
	            // Posição

	            frame.setLocation(
	            	window.getLocationX(),
	            	window.getLocationY()
	            );
	
	            // Comportamento

	            frame.setDefaultCloseOperation(
	                window.getDefaultCloseOperation()
	            );

	            frame.setResizable(window.isResizable());

	            frame.setAlwaysOnTop(window.isAlwaysOnTop());

	            frame.setFocusable(window.isFocusable());

	            frame.setFocusableWindowState(window.isFocusableWindowState());

	            frame.setAutoRequestFocus(window.isAutoRequestFocus());

	            frame.setEnabled(window.isEnabled());

	            // Estado da janela

	            frame.setExtendedState(window.getExtendedState());

	            frame.setUndecorated(window.isUndecorated());

	            frame.setOpacity(window.getOpacity());
	
	            // Aparência

	            frame.setCursor(Cursor.getDefaultCursor());
	
	            JComponent content = Engine.make( root );
	
	    		if ( content != null ) {

	    			frame.setContentPane(content);

	    		}
	
	            // Renderização e exibição
	
	            frame.pack();
	
	            frame.setLocationRelativeTo(
	        		window.getLocationRelativeTo()
	        	);
	
	            frame.setVisible( window.isVisible() );
        	}
		);

		return frame;
	}

}
