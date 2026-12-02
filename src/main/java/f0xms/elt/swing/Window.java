
package f0xms.elt.swing;

import static f0xms.elt.swing.Factory.Frame;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.image.BufferedImage;
import java.util.function.Supplier;

import javax.swing.JFrame;

public class Window {

	private final Element frame;

	private String
		title = "",
		name  = "";

	private int
	 	defaultCloseOperation = JFrame.EXIT_ON_CLOSE,
		extendedState         = JFrame.NORMAL;

	private int
		locationX  = 0,
		locationY  = 0,
		width      = 0,
		height     = 0,
		maxWidth   = 0,
		maxHeight  = 0,
		minWidth   = 0,
		minHeight  = 0,
		prefWidth  = 0,
		prefHeight = 0;

	private float
		opacity  = 1.0f;

	private boolean
		resizable            = true,
	    alwaysOnTop          = false,
	    focusable            = true,
	    focusableWindowState = true,
	    autoRequestFocus     = true,
	    enabled              = true,
		undecorated          = false,
		visible              = false;

	private Cursor cursor = Cursor.getDefaultCursor();
	
	private Component locationRelativeTo = null;
	
	private BufferedImage icon = null;

	public Window(Element frame) {
		this.frame = frame;
	}

	public static Window to( Supplier<Application> supplier )
	{
		 if (supplier == null) {
			 throw new IllegalArgumentException("Application supplier cannot be null.");
		 }
	        
	 	Window window = new Window(Frame());
        
        Application app = supplier.get();
        
        if (app == null) {
        	throw new IllegalStateException("Application supplier returned null.");
        }
        
        app.start(window.getFrame());
        
        return window;
	}

	public Window title( String value ) {
		setTitle(value);
		return this;
	}

	public Window name( String value ) {
		setName(value);
		return this;
	}

	public Window defaultCloseOperation( int i ) {
		setDefaultCloseOperation(i);
		return this;
	}

	public Window extendedState( int i ) {
		setExtendedState(i);
		return this;
	}

	public Window location( int x, int y ) {
		setLocationX(x);
		setLocationY(y);
		return this;
	}

	public Window locationX( int x ) {
		return location( x, getLocationY() );
	}

	public Window locationY( int y ) {
		return location( getLocationX(), y );
	}

	public Window size( int w, int h ) {
		setWidth(w);
		setHeight(h);
		return this;
	}

	public Window width( int w ) {
		return size( w, getHeight() );
	}

	public Window height( int h ) {
		return size( getWidth(), h );
	}

	public Window maxSize( int w, int h ) {
		setMaxWidth(w);
		setMaxHeight(h);
		return this;
	}

	public Window maxWidth( int w ) {
		return maxSize( w, getMaxHeight() );
	}

	public Window maxHeight( int h ) {
		return maxSize( getMaxWidth(), h );
	}

	public Window minSize( int w, int h ) {
		setMinWidth(w);
		setMinHeight(h);
		return this;
	}

	public Window minWidth( int w ) {
		return minSize( w, getMinHeight() );
	}

	public Window minHeight( int h ) {
		return minSize( getMinWidth(), h );
	}

	public Window prefSize( int w, int h ) {
		setPrefWidth(w);
		setPrefHeight(h);
		return this;
	}

	public Window prefWidth( int w ) {
		return prefSize( w, getPrefHeight() );
	}

	public Window prefHeight( int h ) {
		return prefSize( getPrefWidth(), h );
	}

	public Window opacity(float f) {
		setOpacity(f);
		return this;

	}

	public Window resizable(boolean b) {
		setResizable(b);
		return this;
	}

	public Window alwaysOnTop(boolean b) {
		setAlwaysOnTop(b);
		return this;
	}

	public Window focusable(boolean b) {
		setFocusable(b);
		return this;
	}

	public Window focusableWindowState(boolean b) {
		setFocusableWindowState(b);
		return this;
	}

	public Window autoRequestFocus(boolean b) {
		setAutoRequestFocus(b);
		return this;
	}

	public Window enabled(boolean b) {
		setEnabled(b);
		return this;
	}

	public Window undecorated(boolean b) {
		setUndecorated(b);
		return this;
	}

	public Window visible(boolean b) {
		setVisible(b);
		return this;
	}

	public Window show() {
		return visible( true );
	}

	public Window cursor(Cursor c) {
		setCursor(c);
		return this;
	}

	public Window locationRelativeTo(Component c) {
		setLocationRelativeTo(c);
		return this;
	}
	
	public Window iconImage( BufferedImage bi ) {
		setIcon(bi);
		return this;
	}

	// TODO get / set

	public Element getFrame() {
		return frame;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getDefaultCloseOperation() {
		return defaultCloseOperation;
	}

	public void setDefaultCloseOperation(int defaultCloseOperation) {
		this.defaultCloseOperation = defaultCloseOperation;
	}

	public int getExtendedState() {
		return extendedState;
	}

	public void setExtendedState(int extendedState) {
		this.extendedState = extendedState;
	}

	public int getLocationX() {
		return locationX;
	}

	public void setLocationX(int locationX) {
		this.locationX = locationX;
	}

	public int getLocationY() {
		return locationY;
	}

	public void setLocationY(int locationY) {
		this.locationY = locationY;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getMaxWidth() {
		return maxWidth;
	}

	public void setMaxWidth(int maxWidth) {
		this.maxWidth = maxWidth;
	}

	public int getMaxHeight() {
		return maxHeight;
	}

	public void setMaxHeight(int maxHeight) {
		this.maxHeight = maxHeight;
	}

	public int getMinWidth() {
		return minWidth;
	}

	public void setMinWidth(int minWidth) {
		this.minWidth = minWidth;
	}

	public int getMinHeight() {
		return minHeight;
	}

	public void setMinHeight(int minHeight) {
		this.minHeight = minHeight;
	}

	public int getPrefWidth() {
		return prefWidth;
	}

	public void setPrefWidth(int prefWidth) {
		this.prefWidth = prefWidth;
	}

	public int getPrefHeight() {
		return prefHeight;
	}

	public void setPrefHeight(int prefHeight) {
		this.prefHeight = prefHeight;
	}

	public float getOpacity() {
		return opacity;
	}

	public void setOpacity(float opacity) {
		this.opacity = opacity;
	}

	public boolean isResizable() {
		return resizable;
	}

	public void setResizable(boolean resizable) {
		this.resizable = resizable;
	}

	public boolean isAlwaysOnTop() {
		return alwaysOnTop;
	}

	public void setAlwaysOnTop(boolean alwaysOnTop) {
		this.alwaysOnTop = alwaysOnTop;
	}

	public boolean isFocusable() {
		return focusable;
	}

	public void setFocusable(boolean focusable) {
		this.focusable = focusable;
	}

	public boolean isFocusableWindowState() {
		return focusableWindowState;
	}

	public void setFocusableWindowState(boolean focusableWindowState) {
		this.focusableWindowState = focusableWindowState;
	}

	public boolean isAutoRequestFocus() {
		return autoRequestFocus;
	}

	public void setAutoRequestFocus(boolean autoRequestFocus) {
		this.autoRequestFocus = autoRequestFocus;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public boolean isUndecorated() {
		return undecorated;
	}

	public void setUndecorated(boolean undecorated) {
		this.undecorated = undecorated;
	}

	public boolean isVisible() {
		return visible;
	}

	public void setVisible(boolean visible) {
		this.visible = visible;
	}

	public Cursor getCursor() {
		return cursor;
	}

	public void setCursor(Cursor cursor) {
		this.cursor = cursor;
	}

	public Component getLocationRelativeTo() {
		return locationRelativeTo;
	}

	public void setLocationRelativeTo(Component locationRelativeTo) {
		this.locationRelativeTo = locationRelativeTo;
	}

	public BufferedImage getIcon() {
		return icon;
	}

	public void setIcon(BufferedImage icon) {
		this.icon = icon;
	}

}
