
package f0xms.elt.swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;

import javax.swing.SwingUtilities;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.adapters.Bottom;
import f0xms.elt.swing.core.adapters.Button;
import f0xms.elt.swing.core.adapters.Center;
import f0xms.elt.swing.core.adapters.CheckBox;
import f0xms.elt.swing.core.adapters.ComboBox;
import f0xms.elt.swing.core.adapters.Frame;
import f0xms.elt.swing.core.adapters.Input;
import f0xms.elt.swing.core.adapters.Label;
import f0xms.elt.swing.core.adapters.Left;
import f0xms.elt.swing.core.adapters.Panel;
import f0xms.elt.swing.core.adapters.Password;
import f0xms.elt.swing.core.adapters.ProgressBar;
import f0xms.elt.swing.core.adapters.RadioButton;
import f0xms.elt.swing.core.adapters.Right;
import f0xms.elt.swing.core.adapters.Row;
import f0xms.elt.swing.core.adapters.Slider;
import f0xms.elt.swing.core.adapters.Spinner;
import f0xms.elt.swing.core.adapters.TextArea;
import f0xms.elt.swing.core.adapters.Top;
import f0xms.elt.swing.core.adapters.Column;

public final class Factory {

	public static final Prototype<?> EMPTY = null,
		FRAME = Frame.PROTOTYPE,
		PANEL = Panel.PROTOTYPE,
		LABEL = Label.PROTOTYPE,
		INPUT = Input.PROTOTYPE,
		BUTTON = Button.PROTOTYPE,
		PASSWORD = Password.PROTOTYPE,
		TEXT_AREA = TextArea.PROTOTYPE,
		CHECK_BOX = CheckBox.PROTOTYPE,
		RADIO_BUTTON = RadioButton.PROTOTYPE,
		COMBO_BOX = ComboBox.PROTOTYPE,
		SLIDER = Slider.PROTOTYPE,
		PROGRESS_BAR = ProgressBar.PROTOTYPE,
		SPINNER = Spinner.PROTOTYPE,
		COLUMN = null,
		MENU = null,
		MENU_ITEM = null,
		SEPARATOR = null;

	private Factory() {
	}

	public static Element Element(Supplier<Element> sup) {
		if (SwingUtilities.isEventDispatchThread()) {
			return sup.get();
		}

		AtomicReference<Element> result = new AtomicReference<Element>();

		AtomicReference<RuntimeException> failure = new AtomicReference<RuntimeException>();

		try {
			SwingUtilities.invokeAndWait(() -> {
				try {
					result.set(sup.get());
				}
				catch (RuntimeException exception) {
					failure.set(exception);
				}
			});
		}
		catch (InterruptedException exception) {
			Thread.currentThread().interrupt();
			throw new IllegalStateException("Interrupted while creating Swing element.", exception);
		}
		catch (InvocationTargetException exception) {
			throw new IllegalStateException("Could not create Swing element.", exception.getCause());
		}

		if (failure.get() != null) {
			throw failure.get();
		}

		return result.get();
	}

	public static Element Element(Element element) {
		return Element(
			() -> new Element(element)
		);

	}

	public static Element Frame() {
		return Element(() -> new Frame());
	}

	public static Element Label(String value, Consumer<Element> setup) {
		return Element(() -> new Label(value, setup));
	}

	public static Element Label(Consumer<Element> setup) {
		return Label("", setup);
	}

	public static Element Label(String value) {
		return Label(value, root -> {
		});
	}

	public static Element Label() {
		return Label("");
	}

	public static Element Input(String value, Consumer<Element> setup) {
		return Element(() -> new Input(value, setup));
	}

	public static Element Input(Consumer<Element> setup) {
		return Input("", setup);
	}

	public static Element Input(String value) {
		return Input(value, root -> {
		});
	}

	public static Element Input() {
		return Input("");
	}

	public static Element Button(String value, Consumer<Element> setup) {
		return Element(() -> new Button(value, setup));
	}

	public static Element Button(Consumer<Element> setup) {
		return Button("", setup);
	}

	public static Element Button(String value) {
		return Button(value, root -> {
		});
	}

	public static Element Panel(Class<? extends LayoutManager> layout, Consumer<Element> setup, Element... elements) {
		return Element(() -> new Panel(layout, setup, elements));
	}

	public static Element Panel(Consumer<Element> setup, Element... elements) {
		return FlowPanel(setup, elements);
	}

	public static Element Panel(Consumer<Element> setup) {
		return Panel(setup, new Element[0]);
	}

	public static Element BorderPanel(Consumer<Element> setup, Element... elements) {
		return Panel(BorderLayout.class, setup, elements);
	}

	public static Element BorderPanel(Consumer<Element> setup) {
		return BorderPanel(setup, new Element[0]);
	}

	public static Element BorderPanel(Element... elements) {
		return BorderPanel(root -> {
		}, elements);
	}

	public static Element GridPanel(Consumer<Element> setup, Element... elements) {
		return Panel(GridLayout.class, setup, elements);
	}

	public static Element GridPanel(Consumer<Element> setup) {
		return GridPanel(setup, new Element[0]);
	}

	public static Element GridPanel(Element... elements) {
		return GridPanel(root -> {
		}, elements);
	}

	public static Element FlowPanel(Consumer<Element> setup, Element... elements) {
		return Panel(FlowLayout.class, setup, elements);
	}

	public static Element FlowPanel(Consumer<Element> setup) {
		return FlowPanel(setup, new Element[0]);
	}

	public static Element FlowPanel(Element... elements) {
		return FlowPanel(root -> {
		}, elements);
	}

	public static Element Panel(Element... elements) {
		return Panel(root -> {
		}, elements);
	}

	public static Element Password(String value, Consumer<Element> setup) {
		return Element(() -> new Password(value, setup));
	}

	public static Element Password(String value) {
		return Password(value, null);
	}

	public static Element Password() {
		return Password("", null);
	}

	public static Element TextArea(String value, Consumer<Element> setup) {
		return Element(() -> new TextArea(value, setup));
	}

	public static Element TextArea(String value) {
		return TextArea(value, null);
	}

	public static Element TextArea() {
		return TextArea("", null);
	}

	public static Element CheckBox(String value, Consumer<Element> setup) {
		return Element(() -> new CheckBox(value, setup));
	}

	public static Element CheckBox(String value) {
		return CheckBox(value, null);
	}

	public static Element RadioButton(String value, Consumer<Element> setup) {
		return Element(() -> new RadioButton(value, setup));
	}

	public static Element RadioButton(String value) {
		return RadioButton(value, null);
	}

	public static Element ComboBox(Object[] items, Consumer<Element> setup) {
		return Element(() -> new ComboBox(items, setup));
	}

	public static Element ComboBox(Object... items) {
		return ComboBox(items, null);
	}

	public static Element Slider(int minimum, int maximum, int value, Consumer<Element> setup) {
		return Element(() -> new Slider(minimum, maximum, value, setup));
	}

	public static Element Slider(int minimum, int maximum) {
		return Slider(minimum, maximum, minimum, null);
	}

	public static Element ProgressBar(int minimum, int maximum, int value, Consumer<Element> setup) {
		return Element(() -> new ProgressBar(minimum, maximum, value, setup));
	}

	public static Element ProgressBar(int minimum, int maximum) {
		return ProgressBar(minimum, maximum, minimum, null);
	}

	public static Element Spinner() {
		return Element(() -> new Spinner());
	}

	public static Element Menu(String value, Object... labels) {
		throw new UnsupportedOperationException("Menu is not implemented yet.");
	}

	public static Element MenuItem(String value) {
		throw new UnsupportedOperationException("MenuItem is not implemented yet.");
	}

	public static Element Separator() {
		throw new UnsupportedOperationException("Separator is not implemented yet.");
	}

	public static Element Column(Row... elements) {
		return Element(() -> null);
	}
	
	public static Element Column(Element... elements) {
		return Element(() -> new Column(elements) );
	}

	public static Element Row(Element... elements) {
		return Element(() -> null);
	}

	public static Element Top(Consumer<Element> setup, Element element) {
		return Element(() -> new Top(setup, element));
	}

	public static Element Top(Element element) {
		return Top(null, element);
	}

	public static Element Left(Consumer<Element> setup, Element element) {
		return Element(() -> new Left(setup, element));
	}

	public static Element Left(Element element) {
		return Left(null, element);
	}

	public static Element Center(Consumer<Element> setup, Element element) {
		return Element(() -> new Center(setup, element));
	}

	public static Element Center(Element element) {
		return Center(null, element);
	}
	
	public static Element Right(Consumer<Element> setup, Element element) {
		return Element(() -> new Right(setup, element));
	}

	public static Element Right(Element element) {
		return Right(null, element);
	}
	
	public static Element Bottom(Consumer<Element> setup, Element element) {
		return Element(() -> new Bottom(setup, element));
	}

	public static Element Bottom(Element element) {
		return Bottom(null, element);
	}
}
