package f0xms.elt.swing;

import static org.junit.Assert.*;

import java.awt.event.MouseEvent;
import java.util.concurrent.atomic.AtomicInteger;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.junit.Test;

public class ElementTest {

    @Test
    public void factoryCreatesSwingComponents() {
        assertTrue(Factory.Label("Label").getTarget().getRoot() instanceof JLabel);
        assertTrue(Factory.Button("Button").getTarget().getRoot() instanceof JButton);
        assertTrue(Factory.Input().getTarget().getRoot() instanceof JTextField);
        assertTrue(Factory.Panel().getTarget().getRoot() instanceof JPanel);
    }


    @Test
    public void factoryCreatesAdditionalSwingComponents() {
        assertTrue(Factory.Password().getTarget().getRoot() instanceof JPasswordField);
        assertTrue(Factory.TextArea().getTarget().getRoot() instanceof JTextArea);
        assertTrue(Factory.CheckBox("Accept").getTarget().getRoot() instanceof JCheckBox);
        assertTrue(Factory.RadioButton("Option").getTarget().getRoot() instanceof JRadioButton);
        assertTrue(Factory.ComboBox("A", "B").getTarget().getRoot() instanceof JComboBox<?>);
        assertTrue(Factory.Slider(0, 10).getTarget().getRoot() instanceof JSlider);
        assertTrue(Factory.ProgressBar(0, 100).getTarget().getRoot() instanceof JProgressBar);
        assertTrue(Factory.Spinner().getTarget().getRoot() instanceof JSpinner);
    }

    @Test
    public void inputUsesValueAndPlaceholderHandlers() {
        Element input = Factory.Input("value", root ->
                Content.to(root).placeholder("Type here"));

        JTextField field = (JTextField) input.getTarget().getRoot();
        assertEquals("value", field.getText());
    }

    @Test
    public void styleChangesExistingComponent() {
        Element element = Factory.Label("Hello");
        JLabel label = (JLabel) element.getTarget().getRoot();

        Style.to(element).font_size(18).text_color("#123456");

        assertSame(label, element.getTarget().getRoot());
        assertEquals(18, label.getFont().getSize());
        assertEquals(new java.awt.Color(0x12, 0x34, 0x56), label.getForeground());
    }

    @Test
    public void panelAddsRenderedChildren() {
        Element panel = Factory.Panel(
                Factory.Label("A"),
                Factory.Button("B"));

        JPanel rendered = (JPanel) panel.getTarget().getRoot();
        assertEquals(2, rendered.getComponentCount());
    }

    @Test
    public void componentStylesAreRegistered() {
        Element panel = Factory.Panel();
        JPanel rendered = (JPanel) panel.getTarget().getRoot();

        Style.to(panel).background_color("#abcdef").padding(8);

        assertEquals(new java.awt.Color(0xab, 0xcd, 0xef), rendered.getBackground());
        assertNotNull(rendered.getBorder());
    }

    @Test
    public void clickHandlerReceivesMouseClick() {
        Element element = Factory.Label("Click");
        AtomicInteger clicks = new AtomicInteger();

        Event.onClick(element, event -> clicks.incrementAndGet());

        JLabel label = (JLabel) element.getTarget().getRoot();
        MouseEvent click = new MouseEvent(label, MouseEvent.MOUSE_CLICKED,
                System.currentTimeMillis(), 0, 1, 1, 1, false);
        for (java.awt.event.MouseListener listener : label.getMouseListeners()) {
            listener.mouseClicked(click);
        }

        assertEquals(1, clicks.get());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void unsupportedMenuFailsExplicitly() {
        Factory.Menu("File");
    }
}
