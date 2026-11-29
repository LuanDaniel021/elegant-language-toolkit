package f0xms.elt.swing;

import static org.junit.Assert.*;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.junit.Test;

public class ElementTest {
    @Test public void factoryDeclaresAttributes() {
        Element label = Factory.Label("Hello");
        assertEquals("Hello", label.get("text"));
        Style.to(label).font_size(18).text_color("#123456");
        assertEquals("18", label.get(Style.FONT_SIZE));
        assertEquals("#123456", label.get(Style.FONT_COLOR));
    }

    @Test public void rendererCreatesSupportedComponents() {
        assertTrue(Engine.make(Factory.Label("Label")) instanceof JLabel);
        assertTrue(Engine.make(Factory.Button("Button")) instanceof JButton);
        assertTrue(Engine.make(Factory.Input()) instanceof JTextField);
    }

    @Test public void panelRendersChildrenAndGridLayout() {
        Element panel = Factory.Panel(Factory.Label("A"), Factory.Button("B"));
        Layout.to(panel).grid_columns(2).gap(8);
        JPanel rendered = (JPanel) Engine.make(panel);
        assertEquals(2, rendered.getComponentCount());
        assertTrue(rendered.getLayout() instanceof GridLayout);
        assertEquals(2, ((GridLayout) rendered.getLayout()).getColumns());
    }

    @Test public void panelDefaultsToFlowLayout() {
        assertTrue(((JPanel) Engine.make(Factory.Panel())).getLayout() instanceof FlowLayout);
    }

    @Test public void inputSupportsTextAndPlaceholder() {
        Element input = Factory.Input();
        Content.to(input).text("value").placeholder("Type here");
        JTextField rendered = (JTextField) Engine.make(input);
        assertEquals("value", rendered.getText());
    }
}