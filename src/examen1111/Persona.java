package examen1111;



public class Persona extends Thread{
	private int pisoActual;
	private int pisoDestino;
	private Ascensor ascensor;

	
	
	
	public Persona (String nombre) {
		super (nombre);


	}
	
	public void run() {
		try {
			
			this.pisoActual =(int)(Math.random()*20);
			
			System.out.println(getName()+" se encuentra en el piso "+pisoActual+" y va al ascensor.");
			Thread.sleep((long) (Math.random() * 1500 + 500));			
			ascensor.entrar(getName(), pisoDestino);
			
			ascensor.salir(getName());
			
			
			
			
			
			
		}catch (InterruptedException e) {
			System.out.println(getName()+" interrumpida.");
		}
	}

}
