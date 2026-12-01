package f0xms.elt.swing;

public class Listener extends Domain {

	public Listener(Element element) {
		super(element);
	}
	
	public static Listener to( Element e ) {
		return new Listener(e);
	}
	
    public Listener windowClosing(Event e) {
    	return this;
    }

    public Listener windowOpened(Event e) {
        return this;
    }

    public Listener windowClosed(Event e) {
        return this;
    }

    public Listener windowIconified(Event e) {
        return this;
    }

    public Listener windowDeiconified(Event e) {
        return this;
    }

    public Listener windowActivated(Event e) {
        return this;
    }

    public Listener windowDeactivated(Event e) {
        return this;
    }
	
	public Listener resized( Event... c ) {
		return this;
	}
	
	public Listener moved( Event... c ) {
		return this;
	}
	
	public Listener click( Event... c ) {
		return this;
	}

}
