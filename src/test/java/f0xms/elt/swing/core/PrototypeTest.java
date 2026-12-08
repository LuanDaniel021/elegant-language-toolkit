package f0xms.elt.swing.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.fail;

import java.util.HashMap;

import javax.swing.JLabel;

import org.junit.Test;

import f0xms.elt.core.Constants;

public class PrototypeTest {

    @Test
    public void acceptInvokesRegisteredHandlerWithRootAndValue() {
        JLabel label = new JLabel();
        Prototype<JLabel> prototype = new Prototype<JLabel>(label, new HashMap<Constants, java.util.function.BiConsumer<JLabel, Object>>());

        prototype.put(f0xms.elt.swing.core.constants.Content.CONTENT_TEXT, (component, value) -> component.setText((String) value));
        prototype.accept(f0xms.elt.swing.core.constants.Content.CONTENT_TEXT, "ELT");

        assertEquals("ELT", label.getText());
    }

    @Test
    public void acceptIgnoresNullValuesAndUnknownHandlers() {
        JLabel label = new JLabel("initial");
        Prototype<JLabel> prototype = new Prototype<JLabel>(label, new HashMap<Constants, java.util.function.BiConsumer<JLabel, Object>>());

        prototype.accept(f0xms.elt.swing.core.constants.Content.CONTENT_TEXT, null);
        prototype.accept(f0xms.elt.swing.core.constants.Content.CONTENT_SRC, "unused");

        assertEquals("initial", label.getText());
    }

    @Test
    public void putAndGetExposeRegisteredHandler() {
        JLabel label = new JLabel();
        Prototype<JLabel> prototype = new Prototype<JLabel>(label, new HashMap<Constants, java.util.function.BiConsumer<JLabel, Object>>());

        java.util.function.BiConsumer<JLabel, Object> handler = (component, value) -> component.setText((String) value);
        prototype.put(f0xms.elt.swing.core.constants.Content.CONTENT_TEXT, handler);

        assertSame(handler, prototype.get(f0xms.elt.swing.core.constants.Content.CONTENT_TEXT));
        assertNull(prototype.get(f0xms.elt.swing.core.constants.Content.CONTENT_SRC));
    }

    @Test
    public void putRejectsNullKey() {
        Prototype<JLabel> prototype = new Prototype<JLabel>(new JLabel(), new HashMap<Constants, java.util.function.BiConsumer<JLabel, Object>>());

        try {
            prototype.put(null, (component, value) -> component.setText((String) value));
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException expected) {
            // expected
        }
    }

    @Test
    public void putRejectsNullHandler() {
        Prototype<JLabel> prototype = new Prototype<JLabel>(new JLabel(), new HashMap<Constants, java.util.function.BiConsumer<JLabel, Object>>());

        try {
            prototype.put(f0xms.elt.swing.core.constants.Content.CONTENT_TEXT, null);
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException expected) {
            // expected
        }
    }
}
