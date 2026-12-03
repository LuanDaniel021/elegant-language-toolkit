# Elegant-Language-Toolkit

## Demo

### Invocação e configuracao da janela.

```


// para usar `JFrame.constants`.
import javax.swing.JFrame;

import f0xms.elt.swing.Application;
import f0xms.elt.swing.Window;

public class Main {

	public static void main(String[] args) {
		Application.invoke(
			Window.to( App::new )
				.title("My Application")
            .name("main-window")
            .size(1000, 700)
            .minSize(600, 400)
            .maxSize(1600, 1200)
            .prefSize(1000, 700)
            .locationRelativeTo(null)
            .location(200, 100)
            .resizable(true)
            .alwaysOnTop(false)
            .focusableWindowState(true)
            .autoRequestFocus(true)
	        	.enabled(true)
	        	.visible(false)
	        	.defaultCloseOperation( JFrame.EXIT_ON_CLOSE )
	        	.extendedState(JFrame.NORMAL)
	        	.undecorated(false)
	        	.opacity(1.0f)
	        	.cursor(Cursor.getDefaultCursor())
	        	.iconImage(icon)
				.show()
		);
	}

}
````

### Uso Fluent Interface

```
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;

import static f0xms.elt.swing.Factory.*;

import f0xms.elt.swing.domain.Style;
import f0xms.elt.swing.domain.Layout;
import f0xms.elt.swing.domain.Content;

import f0xms.elt.swing.Element;

public class App implements Application {

	// estilo armazenado e sem aplicacao direta.

	Style btn = new Style()
		.text_color("green")
		.font_name("ARIAL")
		.font_style("ITALIC")
		.font_weight(0.5f)
	;

	@Override
	public void start( Element frame )
	{
		frame.set( Content.ROOT,
		
			// Panel ( Cosumer<Element>, Element... children ) 
		
			Panel(
				panel -> {

					Layout.to( panel )
						.spacing(10);
						.gep(10);

				},
				Button( "Hello, World!!!", // new JButton("Hello, World!!!")
					button -> {

						// define o estilo por instancia de `Style`. 

						button.set(Style.SET, btn);


						// exemplo de manipulacao de Style em execucao.

						JButton _button = (JButton) button.getTarget().getRoot();

						_button.addMouseListener(
							new MouseAdapter() {

								@Override
								public void mousePressed( MouseEvent e ) {

									// estilo armazenado e com aplicacao direta.

									Style.to( button )
										.font_size( 24 )
									;

								}

							}
						);

					}

				)

			)
		);

	}

}
```
