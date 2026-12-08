
package f0xms.elt.swing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JSeparator;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import org.junit.Test;

public class ElementTest {

	@Test
	public void factoryCreatesSwingComponents() {
		assertTrue(Factory.Label("Label").getRoot() instanceof JLabel);
		assertTrue(Factory.Button("Button").getRoot() instanceof JButton);
		assertTrue(Factory.TextField().getRoot() instanceof JTextField);
		assertTrue(Factory.Panel().getRoot() instanceof JPanel);
	}

	@Test
	public void factoryCreatesAdditionalSwingComponents() {
		assertTrue(Factory.Password().getRoot() instanceof JPasswordField);
		assertTrue(Factory.TextArea().getRoot() instanceof JTextArea);
		assertTrue(Factory.CheckBox("Accept").getRoot() instanceof JCheckBox);
		assertTrue(Factory.RadioButton("Option").getRoot() instanceof JRadioButton);
		assertTrue(Factory.ComboBox("A", "B").getRoot() instanceof JComboBox<?>);
		assertTrue(Factory.Slider(0, 10).getRoot() instanceof JSlider);
		assertTrue(Factory.ProgressBar(0, 100).getRoot() instanceof JProgressBar);
		assertTrue(Factory.Spinner().getRoot() instanceof JSpinner);
	}

	@Test
	public void styleChangesExistingComponent() {
		Element element = Factory.Label("Hello");
		JLabel label = (JLabel) element.getRoot();

		Styles.to(element).font_size(18).foreground("#123456");

		assertSame(label, element.getRoot());
		assertEquals(18, label.getFont().getSize());
		assertEquals(new java.awt.Color(0x12, 0x34, 0x56), label.getForeground());
	}

	@Test
	public void panelAddsRenderedChildren() {
		Element panel = Factory.Panel(
			Factory.Label("A"),
			Factory.Button("B"));

		JPanel rendered = (JPanel) panel.getRoot();
		assertEquals(2, rendered.getComponentCount());
	}

	@Test
	public void componentStylesAreRegistered() {
		Element panel = Factory.Panel();
		JPanel rendered = (JPanel) panel.getRoot();

		Styles.to(panel).background("#abcdef").border(8);

		assertEquals(new java.awt.Color(0xab, 0xcd, 0xef), rendered.getBackground());
		assertNotNull(rendered.getBorder());
	}

	@Test
	public void factoryCreatesMenuComponents() {
		Element menu = Factory.Menu("File", "New", "Open");
		Element item = Factory.MenuItem("Save");
		Element separator = Factory.Separator();

		assertTrue(menu.getRoot() instanceof JMenu);
		assertTrue(item.getRoot() instanceof JMenuItem);
		assertTrue(separator.getRoot() instanceof JSeparator);
		assertEquals(2, ((JMenu) menu.getRoot()).getItemCount());
	}

	@Test
	public void menuAcceptsExistingElementItems() {
		Element item = Factory.MenuItem("Exit");
		Element menu = Factory.Menu("File", item, Factory.Separator());

		JMenu rendered = (JMenu) menu.getRoot();
		assertEquals(2, rendered.getMenuComponentCount());
		assertSame(item.getRoot(), rendered.getMenuComponent(0));
		assertTrue(rendered.getMenuComponent(1) instanceof JSeparator);
	}

	@Test(expected = IllegalArgumentException.class)
	public void menuRejectsUnsupportedItems() {
		Factory.Menu("File", Integer.valueOf(10));
	}
}
