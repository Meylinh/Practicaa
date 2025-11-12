package arquitectura_mvc;

import javax.swing.SwingUtilities;

public class Demo {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Modelo modelo = new Modelo();
			Vista vista = new Vista();
			Control control = new Control(modelo,vista);
			
			vista.setVisible(true);
			vista.updateCount(modelo.getCount());
		});
	

	}

}
