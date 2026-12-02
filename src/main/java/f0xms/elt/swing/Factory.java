package f0xms.elt.swing;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

import javax.swing.SwingUtilities;

public final class Factory {

    public static final Prototype<?>
        SEPARATOR = null,
        FRAME     = Frame.PROTOTYPE,
        PANEL     = Panel.PROTOTYPE,
        LABEL     = Label.PROTOTYPE,
        INPUT     = Input.PROTOTYPE,
        BUTTON    = Button.PROTOTYPE,
        PASSWORD = Password.PROTOTYPE,
        TEXT_AREA = TextArea.PROTOTYPE,
        CHECK_BOX = CheckBox.PROTOTYPE,
        RADIO_BUTTON = RadioButton.PROTOTYPE,
        COMBO_BOX = ComboBox.PROTOTYPE,
        SLIDER = Slider.PROTOTYPE,
        PROGRESS_BAR = ProgressBar.PROTOTYPE,
        SPINNER = Spinner.PROTOTYPE,
        MENU      = null,
        MENU_ITEM = null;

    private Factory() {
    }

    public static Element Element(Prototype<?> prototype, Consumer<Element> setup, Element... elements) {
        if (prototype == null) {
            throw new IllegalArgumentException("Prototype cannot be null.");
        }

        if (SwingUtilities.isEventDispatchThread()) {
            return create(prototype, setup);
        }

        AtomicReference<Element> result = new AtomicReference<Element>();
        AtomicReference<RuntimeException> failure = new AtomicReference<RuntimeException>();

        try {
            SwingUtilities.invokeAndWait(() -> {
                try {
                    result.set(create(prototype, setup));
                } catch (RuntimeException exception) {
                    failure.set(exception);
                }
            });
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while creating Swing element.", exception);
        } catch (InvocationTargetException exception) {
            throw new IllegalStateException("Could not create Swing element.", exception.getCause());
        }

        if (failure.get() != null) {
            throw failure.get();
        }

        return result.get();
    }

    private static Element create(Prototype<?> prototype, Consumer<Element> setup) {
        Element element = new Element(prototype);
        Toolset.make(element);

        if (setup != null) {
            setup.accept(element);
        }

        return element;
    }

    public static Element Frame() {
        return Element(FRAME, root -> {});
    }

    public static Element Label(String value, Consumer<Element> setup) {
        return Element(LABEL, root -> {
            root.set(Content.TEXT, value);
            if (setup != null) {
                setup.accept(root);
            }
        });
    }

    public static Element Label(Consumer<Element> setup) {
        return Label("", setup);
    }

    public static Element Label(String value) {
        return Label(value, root -> {});
    }

    public static Element Label() {
        return Label("");
    }

    public static Element Input(String value, Consumer<Element> setup) {
        return Element(INPUT, root -> {
            root.set(Content.VALUE, value);
            root.set(Content.PLACEHOLDER, null);
            if (setup != null) {
                setup.accept(root);
            }
        });
    }

    public static Element Input(Consumer<Element> setup) {
        return Input("", setup);
    }

    public static Element Input(String value) {
        return Input(value, root -> {});
    }

    public static Element Input() {
        return Input("");
    }

    public static Element Button(String value, Consumer<Element> setup) {
        return Element(BUTTON, root -> {
            root.set(Content.TEXT, value);
            if (setup != null) {
                setup.accept(root);
            }
        });
    }

    public static Element Button(Consumer<Element> setup) {
        return Button("", setup);
    }

    public static Element Button(String value) {
        return Button(value, root -> {});
    }

    public static Element Panel(Consumer<Element> setup, Element... elements) {
        return Element(PANEL, root -> {
            List<Element> children = new ArrayList<Element>();

            for (Element child : elements) {
                if (child == null) {
                    throw new IllegalArgumentException("Child elements cannot be null.");
                }
                children.add(child);
            }

            root.set(Content.CHILDREN, children);

            if (setup != null) {
                setup.accept(root);
            }
        }, elements);
    }

    public static Element Panel(Consumer<Element> setup) {
        return Panel(setup, new Element[0]);
    }

    public static Element Panel(Element... elements) {
        return Panel(root -> {}, elements);
    }


    public static Element Password(String value, Consumer<Element> setup) {
        return Element(PASSWORD, root -> {
            root.set(Content.VALUE, value);
            if (setup != null) setup.accept(root);
        });
    }
    public static Element Password(String value) { return Password(value, null); }
    public static Element Password() { return Password("", null); }

    public static Element TextArea(String value, Consumer<Element> setup) {
        return Element(TEXT_AREA, root -> {
            root.set(Content.VALUE, value);
            if (setup != null) setup.accept(root);
        });
    }
    public static Element TextArea(String value) { return TextArea(value, null); }
    public static Element TextArea() { return TextArea("", null); }

    public static Element CheckBox(String text, Consumer<Element> setup) {
        return Element(CHECK_BOX, root -> {
            root.set(Content.TEXT, text);
            if (setup != null) setup.accept(root);
        });
    }
    public static Element CheckBox(String text) { return CheckBox(text, null); }

    public static Element RadioButton(String text, Consumer<Element> setup) {
        return Element(RADIO_BUTTON, root -> {
            root.set(Content.TEXT, text);
            if (setup != null) setup.accept(root);
        });
    }
    public static Element RadioButton(String text) { return RadioButton(text, null); }

    public static Element ComboBox(Object[] items, Consumer<Element> setup) {
        return Element(COMBO_BOX, root -> {
            root.set(Content.ITEMS, items);
            if (setup != null) setup.accept(root);
        });
    }
    public static Element ComboBox(Object... items) { return ComboBox(items, null); }

    public static Element Slider(int minimum, int maximum, int value, Consumer<Element> setup) {
        return Element(SLIDER, root -> {
            root.set(Content.MINIMUM, minimum);
            root.set(Content.MAXIMUM, maximum);
            root.set(Content.VALUE, value);
            if (setup != null) setup.accept(root);
        });
    }
    public static Element Slider(int minimum, int maximum) {
        return Slider(minimum, maximum, minimum, null);
    }

    public static Element ProgressBar(int minimum, int maximum, int value, Consumer<Element> setup) {
        return Element(PROGRESS_BAR, root -> {
            root.set(Content.MINIMUM, minimum);
            root.set(Content.MAXIMUM, maximum);
            root.set(Content.VALUE, value);
            if (setup != null) setup.accept(root);
        });
    }
    public static Element ProgressBar(int minimum, int maximum) {
        return ProgressBar(minimum, maximum, minimum, null);
    }

    public static Element Spinner() { return Element(SPINNER, root -> {}); }

    public static Element Menu(String text, Object... labels) {
        throw new UnsupportedOperationException("Menu is not implemented yet.");
    }

    public static Element MenuItem(String text) {
        throw new UnsupportedOperationException("MenuItem is not implemented yet.");
    }

    public static Element Separator() {
        throw new UnsupportedOperationException("Separator is not implemented yet.");
    }
}
