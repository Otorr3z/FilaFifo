package view;

import controller.FilafifoController;

public class FilaFifo{
	public static void main(String [] args) {
		try{
			FilafifoController obj = new FilafifoController();
			system.out.println( obj.teste() );
			
		} catch ( Exception e ) {
			e.printStackTrace();
		}
	}
}