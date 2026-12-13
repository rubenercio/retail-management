package presentacion.factoriaGUI;

import presentacion.guis.IGUI;

public abstract class FactoriaGUI {
	private static FactoriaGUI instance;
	
	public static FactoriaGUI getInstance() {
		if (instance == null)
			instance = new FactoriaGUIImp();
		return instance;
	}
	
	public abstract IGUI generateGUI(int evento);
}
