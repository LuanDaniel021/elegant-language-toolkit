# Elegant-Language-Toolkit

## Demo

### Invocação e configuracao da janela.

```
import f0xms.elt.swing.Application;
import f0xms.elt.swing.Window;

public class Main {

	public static void main(String[] args) {
		Application.invoke(
			Window.to( App::new )
				.title("My Swing Window!")
				.show()
		);
	}

}
````

### Uso convencional.

````
import static f0xms.elt.swing.Factory.*;

import f0xms.elt.swing.Element;

public class App implements Application {

	@Override
	public void start( Element frame ) {
		frame.set("root",
			Panel(
				Button("Hello, World!!!")
			)
		);
		
	}
	
}
```