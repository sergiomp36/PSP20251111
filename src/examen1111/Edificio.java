package examen1111;

public class Edificio {
	
	public static void main(String[] args) throws InterruptedException{
		
		int capacidadAscensor = 8;
		int numPersonas = 100;
		Ascensor[] ascensores = new Ascensor[2];
		Persona[] personas = new Persona[numPersonas];
		
		for (int i = 0 ; i<ascensores.length ; i++) {
			ascensores[i] = new Ascensor (capacidadAscensor,i);
		}
		
		for (int i = 0 ; i<personas.length ; i++) {
			personas[i] = new Persona("Persona - " + (i + 1));
            personas[i].start();
		}
		
		
		for (Persona p : personas) {
            p.join();
        }

        System.out.println("\n Simulación finalizada.");
		

	}
	
	
	

}
