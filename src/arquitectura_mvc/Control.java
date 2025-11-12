package arquitectura_mvc;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Control {
	 
		private Modelo modelo;
		private Vista vista;
		public Control(Modelo modelo, Vista vista){
			this.modelo = modelo;
			this.vista = vista;
			
			this.vista.addIncrementListener(new IncrementListener());
			this.vista.addDecrementListener(new DecrementListener());
			
		} 
		
	
		class IncrementListener implements ActionListener{
			
			@Override
			public void actionPerformed(ActionEvent e){
				modelo.increment();
				vista.updateCount(modelo.getCount());
			}
		}
		class DecrementListener implements ActionListener{
			
			@Override
			public void actionPerformed(ActionEvent e){
				modelo.decrement();
				vista.updateCount(modelo.getCount());
			}
		}
}
