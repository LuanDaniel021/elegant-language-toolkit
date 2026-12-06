
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.CONTENT;
import static f0xms.elt.swing.core.Constants.CONTENT_CHILD;
import static f0xms.elt.swing.core.Constants.CONTENT_CHILDREN;
import static f0xms.elt.swing.core.Constants.CONTENT_ITEMS;
import static f0xms.elt.swing.core.Constants.CONTENT_MAXIMUM;
import static f0xms.elt.swing.core.Constants.CONTENT_MINIMUM;
import static f0xms.elt.swing.core.Constants.CONTENT_PLACEHOLDER;
import static f0xms.elt.swing.core.Constants.CONTENT_ROOT;
import static f0xms.elt.swing.core.Constants.CONTENT_SELECTED;
import static f0xms.elt.swing.core.Constants.CONTENT_SRC;
import static f0xms.elt.swing.core.Constants.CONTENT_TEXT;
import static f0xms.elt.swing.core.Constants.CONTENT_VALUE;

import f0xms.elt.core.Fluent;
import f0xms.elt.core.Prototype;
import f0xms.elt.swing.core.Constants;

public class Content implements Fluent {

	public static final Constants SET = CONTENT,
		ROOT = CONTENT_ROOT,
		VALUE = CONTENT_VALUE,
		TEXT = CONTENT_TEXT,
		ITEMS = CONTENT_ITEMS,
		SRC = CONTENT_SRC,
		PLACEHOLDER = CONTENT_PLACEHOLDER,
		CHILD = CONTENT_CHILD,
		CHILDREN = CONTENT_CHILDREN,
		SELECTED = CONTENT_SELECTED,
		MINIMUM = CONTENT_MINIMUM,
		MAXIMUM = CONTENT_MAXIMUM;

	public static final Constants[] KEYS = {
		ROOT,
		VALUE,
		TEXT,
		ITEMS,
		SRC,
		PLACEHOLDER,
		CHILD,
		CHILDREN,
		SELECTED,
		MINIMUM,
		MAXIMUM,
	};

	private Object type = "default",
		root,
		value,
		text,
		items,
		src,
		placeholder,
		child,
		children,
		selected,
		minimum,
		maximum;

	private Element element;

	public Content(Element element) {
		this.element = element;
	}

	public Content() {
		this(null);
	}

	public static Content to(Element element) {
		return new Content(element);
	}

	public static Object[] valuesOf(Content content) {
		return new Object[] {
			content.getRoot(),
			content.getValue(),
			content.getText(),
			content.getItems(),
			content.getSrc(),
			content.getPlaceholder(),
			content.getChild(),
			content.getChildren(),
			content.getSelected(),
			content.getMinimum(),
			content.getMaximum(),
		};
	}

	public Content src(String value) {
		apply(SRC, value);
		return this;
	}

	public Content text(String value) {
		apply(TEXT, value);
		return this;
	}

	public Content placeholder(String value) {
		apply(PLACEHOLDER, value);
		return this;
	}

	// TODO get/set

	public Object getType() {
		return type;
	}

	public void setType(Object type) {
		this.type = type;
	}

	public Object getRoot() {
		return root;
	}

	public void setRoot(Object root) {
		this.root = root;
	}

	public Object getValue() {
		return value;
	}

	public void setValue(Object value) {
		this.value = value;
	}

	public Object getText() {
		return text;
	}

	public void setText(Object text) {
		this.text = text;
	}

	public Object getItems() {
		return items;
	}

	public void setItems(Object items) {
		this.items = items;
	}

	public Object getSrc() {
		return src;
	}

	public void setSrc(Object src) {
		this.src = src;
	}

	public Object getPlaceholder() {
		return placeholder;
	}

	public void setPlaceholder(Object placeholder) {
		this.placeholder = placeholder;
	}

	public Object getChild() {
		return child;
	}

	public void setChild(Object child) {
		this.child = child;
	}

	public Object getChildren() {
		return children;
	}

	public void setChildren(Object children) {
		this.children = children;
	}

	public Object getSelected() {
		return selected;
	}

	public void setSelected(Object selected) {
		this.selected = selected;
	}

	public Object getMinimum() {
		return minimum;
	}

	public void setMinimum(Object minimum) {
		this.minimum = minimum;
	}

	public Object getMaximum() {
		return maximum;
	}

	public void setMaximum(Object maximum) {
		this.maximum = maximum;
	}

	@Override
	public Object[] getValues() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public f0xms.elt.core.Constants[] getKeys() {
		// TODO Auto-generated method stub
		return null;
	}

	public Prototype<?> getPrototype() {
		return element.getPrototype();
	}

}
