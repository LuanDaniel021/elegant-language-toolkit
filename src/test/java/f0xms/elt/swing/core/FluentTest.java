package f0xms.elt.swing.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

import java.util.HashMap;

import javax.swing.JLabel;

import org.junit.Test;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.constants.Style;
import f0xms.elt.swing.core.adapters.Component;

public class FluentTest {

    private static final Constants KEY = Style.STYLE_FONT_SIZE;

    private static class TestFluent extends Fluent<TestFluent> {

        TestFluent(Prototype<?> prototype) {
            super(prototype, KEY);
        }

        TestFluent fontSize(float value) {
            return setValue(KEY, value);
        }
    }

    @Test
    public void eachFluentInstanceOwnsItsValues() {
        TestFluent first = new TestFluent(null).fontSize(12);
        TestFluent second = new TestFluent(null).fontSize(24);

        assertNotSame(first.getValues(), second.getValues());
        assertEquals(Float.valueOf(12), first.getValues().get(KEY));
        assertEquals(Float.valueOf(24), second.getValues().get(KEY));
    }

    @Test
    public void applyTransfersValuesToAnotherFluentAndItsPrototype() {
        JLabel label = new JLabel();
        Prototype<JLabel> prototype = Component.setup(
            new Prototype<JLabel>(label, new HashMap<Constants, java.util.function.BiConsumer<JLabel, Object>>())
        );

        TestFluent source = new TestFluent(null).fontSize(19);
        TestFluent target = new TestFluent(prototype);

        target.apply(source);

        assertEquals(Float.valueOf(19), target.getValues().get(KEY));
        assertEquals(19, label.getFont().getSize());
    }
}
