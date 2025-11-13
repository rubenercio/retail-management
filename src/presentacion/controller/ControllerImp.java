package presentacion.controller;

import presentacion.command.Command;
import presentacion.command.CommandFactory;
import presentacion.factoriaGUI.FactoriaGUI;
import presentacion.guis.IGUI;
import utils.Pair;

public class ControllerImp extends Controller {
	
	@Override
	public void action(int evento, Object transfer) {
		Command command = CommandFactory.getInstance().getCommand(evento);
		IGUI gui;
		if (command == null) {
			gui = FactoriaGUI.getInstance().generateGUI(evento);
			gui.actualizar(evento, transfer);
		} else {
			Pair<Integer, Object> res = command.execute(transfer);
			gui = FactoriaGUI.getInstance().generateGUI(res.getKey());
			gui.actualizar(res.getKey(), res.getValue());
		}
		
	}
}
