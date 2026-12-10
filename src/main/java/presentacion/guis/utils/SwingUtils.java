package presentacion.guis.utils;

import java.awt.Component;
import java.awt.Dimension;

public class SwingUtils {
	public static void changeComponentSize(Component c, Dimension d) {
		c.setPreferredSize(d);
		c.setMaximumSize(d);
		c.setMinimumSize(d);
	}

}
