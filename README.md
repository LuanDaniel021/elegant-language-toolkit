# Elegant Language Toolkit

ELT is a small Java toolkit for describing Swing interfaces through elements,
prototypes and property domains.

## Requirements

- Java 8 or newer
- Maven 3.6 or newer

## Run the tests

```sh
mvn test
```

## Basic application

```java
import f0xms.elt.swing.Application;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Window;
import static f0xms.elt.swing.Factory.*;

public class Main {
    public static void main(String[] args) {
        Application.invoke(Window.to(App::new).title("My Swing Window").show());
    }

    public static class App implements Application {
        @Override
        public void start(Element frame) {
            frame.set("root", Panel(Label("Welcome"), Button("Continue")));
        }
    }
}
```

## Configure an element

```java
Element title = Label("Welcome");
Style.to(title).font_size(24).font_bold(true).text_color("#FFFFFF");
```

## Configure a panel

```java
Element content = Panel(Label("Name"), Input());
Layout.to(content).grid_columns(2).gap(12);
```

`put` creates or replaces an attribute. `set` changes an attribute that has
already been declared by the element or explicitly created with `put`.
