
package f0xms.elt.swing;

import static f0xms.elt.swing.Factory.Frame;

import java.awt.Cursor;
import java.awt.Dimension;
import java.util.function.Function;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public interface Application {

	public void start(Element frame);

	public static void invoke(Window window) {

		if (window == null) {
			throw new IllegalArgumentException("Window cannot be null.");
		}

		SwingUtilities.invokeLater(
			() -> {
				Function<Element, Application> application = window.getApplication();

				Element frame = Frame();
				
				Application app = application.apply( frame );

				if (app == null) {
					throw new IllegalStateException("Application supplier returned null.");
				}

				JFrame jFrame = (JFrame) frame.getRoot();

				// Identificação

				jFrame.setTitle(window.getTitle());

				jFrame.setName(window.getName());

				jFrame.setIconImage(window.getIcon());

				// Dimensões

				jFrame.setSize(window.getWidth(), window.getHeight());

				jFrame.setMinimumSize(
					new Dimension(
						window.getMinWidth(),
						window.getMinHeight()
					)
				);

				jFrame.setMaximumSize(
					new Dimension(
						window.getMaxWidth(),
						window.getMaxHeight()
					)
				);

				jFrame.setPreferredSize(
					new Dimension(
						window.getPrefWidth(),
						window.getPrefHeight()
					)
				);

				// Posição

				jFrame.setLocation(
					window.getLocationX(),
					window.getLocationY()
				);

				// Comportamento

				jFrame.setDefaultCloseOperation(
					window.getDefaultCloseOperation()
				);

				jFrame.setResizable(window.isResizable());

				jFrame.setAlwaysOnTop(window.isAlwaysOnTop());

				jFrame.setFocusable(window.isFocusable());

				jFrame.setFocusableWindowState(window.isFocusableWindowState());

				jFrame.setAutoRequestFocus(window.isAutoRequestFocus());

				jFrame.setEnabled(window.isEnabled());

				// Estado da janela

				jFrame.setExtendedState(window.getExtendedState());

				jFrame.setUndecorated(window.isUndecorated());

				jFrame.setOpacity(window.getOpacity());

				// Aparência

				jFrame.setCursor(Cursor.getDefaultCursor());

				// Renderização e exibição

				jFrame.pack();

				jFrame.setLocationRelativeTo(
					window.getLocationRelativeTo()
				);

				jFrame.setVisible(window.isVisible());
			}
		);

	}

}
