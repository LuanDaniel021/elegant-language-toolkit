package f0xms.elt.swing;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public final class Factory {
    public static final Prototype
        FRAME = new Frame(),
        PANEL = new Panel(),
        LABEL = new Label(),
        INPUT = new Input(),
        BUTTON = new Button();

    private Factory() {
    }

    public static Element Element(Prototype prototype, Consumer<Element> setup, Element... elements) {
        if (prototype == null) throw new IllegalArgumentException("Prototype cannot be null.");
        Element element = new Element(prototype);
        if (setup != null) setup.accept(element);

        if (elements != null && elements.length > 0) {
            List<Element> children = element._get("children");
            if (children == null) {
                children = new ArrayList<>();
                element.put("children", children);
            }
            for (Element child : elements) {
                if (child == null) throw new IllegalArgumentException("Child elements cannot be null.");
                children.add(child);
            }
        }
        return element;
    }

    public static Element Frame() {
        return Element(FRAME, root -> root.put("root", null));
    }

    public static Element Label(String value, Consumer<Element> setup) {
        return Element(LABEL, root -> {
            root.put("text", value == null ? "" : value);
            if (setup != null) setup.accept(root);
        });
    }

    public static Element Label(Consumer<Element> setup) { return Label("", setup); }
    public static Element Label(String value) { return Label(value, root -> { }); }
    public static Element Label() { return Label(""); }

    public static Element Input() {
        return Element(INPUT, root -> {
            root.put("text", "");
            root.put("placeholder", null);
        });
    }

    public static Element Button(String value, Consumer<Element> setup) {
        return Element(BUTTON, root -> {
            root.put("text", value == null ? "" : value);
            if (setup != null) setup.accept(root);
        });
    }

    public static Element Button(Consumer<Element> setup) { return Button("", setup); }
    public static Element Button(String value) { return Button(value, root -> { }); }

    public static Element Panel(Element... elements) {
        return Element(PANEL, root -> root.put("children", new ArrayList<Element>()), elements);
    }
}
