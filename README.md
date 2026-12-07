# Elegant Language Toolkit

**Elegant Language Toolkit (ELT)** is a Java toolkit for building Swing interfaces with a declarative, property-oriented API.

Instead of configuring every Swing component through a long sequence of setters, ELT represents UI components as `Element` objects and exposes their properties through focused domains such as `Styles`, `Contents` and `Layouts`.

> **Project status:** ELT is under active development. The core architecture and several Swing adapters are implemented, while some components and layout features are still incomplete.

## Contents

- [Goals](#goals)
- [Requirements](#requirements)
- [Getting started](#getting-started)
- [Creating an application](#creating-an-application)
- [Creating elements](#creating-elements)
- [Configuring properties](#configuring-properties)
- [Core concepts](#core-concepts)
- [Available components](#available-components)
- [Build and tests](#build-and-tests)

## Goals

ELT aims to:

- Make Swing UI construction more expressive without hiding Swing itself.
- Keep the public API focused on elements and properties rather than repetitive setter calls.
- Reuse common component behavior through Swing's component hierarchy.
- Separate window configuration from application content.
- Keep the resulting UI based on ordinary Swing components.

ELT is not intended to replace Swing. It provides another way to describe and configure Swing interfaces.

## Requirements

- Java 8 or newer
- Maven

## Getting started

Clone the repository and build the project:

```sh
git clone https://github.com/LuanDaniel021/elegant-language-toolkit.git
cd elegant-language-toolkit
mvn test
```

The project currently uses Maven and targets Java 8.

## Creating an application

An application implements `Application`. Its `start` method receives the root `Element` associated with the window.

```java
import f0xms.elt.swing.Application;
import f0xms.elt.swing.Contents;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Window;

import static f0xms.elt.swing.Factory.*;

public class Main {

    public static void main(String[] args) {
        Application.invoke(
            Window.to(App::new)
                .title("My Swing Application")
                .show()
        );
    }

    public static class App implements Application {

        @Override
        public void start(Element frame) {
            frame.set(
                Contents.ROOT,
                Panel(
                    Label("Welcome to ELT"),
                    Button("Continue")
                )
            );
        }
    }
}
```

The responsibilities are intentionally separated:

- `Window` describes the native window and its configuration.
- `Application` describes the application content.
- `Element` represents a UI element.
- `Factory` provides methods for creating elements.

## Creating elements

Use the static methods in `Factory` to create components:

```java
import static f0xms.elt.swing.Factory.*;

Element title = Label("Welcome");
Element action = Button("Continue");
Element input = Input();
Element content = Panel(title, input, action);
```

Panels can also be created with a specific Swing layout:

```java
Element content = BorderPanel(
    Top(Label("Header")),
    Center(Panel(
        Label("Content")
    )),
    Bottom(Button("Continue"))
);
```

The factory includes constructors for common controls and panel layouts. See [Available components](#available-components) for the current scope.

## Configuring properties

ELT groups related properties into domains. Each domain can be obtained for an element with its `to` method.

### Styles

```java
import f0xms.elt.swing.Styles;

Element title = Label("Welcome");

Styles.to(title)
    .font_size(24)
    .font_style("bold")
    .foreground("#FFFFFF");
```

### Contents

```java
import f0xms.elt.swing.Contents;

Element label = Label();

Contents.to(label)
    .text("Hello, world!");
```

### Layouts

```java
import f0xms.elt.swing.Layouts;

Element content = Panel(
    Label("Name"),
    Input()
);

Layouts.to(content)
    .gap(12)
    .grid_columns(2);
```

The available properties depend on the element's adapter. A property is applied when the corresponding adapter provides a handler for it.

## Core concepts

ELT is organized around a small set of concepts.

### Element

An `Element` is the public representation of a UI component. It exposes a small property-setting operation:

```java
element.set(Styles.FONT_SIZE, 18);
```

The element delegates the operation to its associated prototype.

### Prototype

A `Prototype` owns the underlying Swing object (the root) and the handlers capable of applying properties to it.

This keeps the public element API independent from the concrete setter methods of each Swing component.

### Fluent

Property domains such as `Styles`, `Contents` and `Layouts` provide expressive methods for setting related values. They share a common Fluent implementation and can apply their values through a prototype.

### Adapters

Adapters connect ELT properties to Swing components. Common behavior is reused where possible through Swing's inheritance hierarchy; component-specific adapters add the behavior that belongs to their component.

## Available components

The factory currently provides constructors for:

- **Basic controls:** `Label`, `Button`, `Input`, `Password`, `TextArea`
- **Selection and value controls:** `CheckBox`, `RadioButton`, `ComboBox`, `Slider`, `Spinner`, `ProgressBar`
- **Containers:** `Panel`, `BorderPanel`, `FlowPanel`, `GridPanel`, `GridBagPanel`
- **Window root:** `Frame`

Some factory methods are present but not implemented yet. In particular, `Menu`, `MenuItem` and `Separator` currently throw `UnsupportedOperationException`. `Row` and some `Column` construction paths are also unfinished.

## Build and tests

Run the test suite with:

```sh
mvn test
```

The project uses JUnit 4 for tests. Swing tests are configured to run in headless mode where possible.

## License

No license has been declared in this repository yet. Until one is added, all rights remain with the copyright holder.
