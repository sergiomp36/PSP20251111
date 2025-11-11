package examen1111;

import java.util.concurrent.Semaphore;

public class Ascensor {
	private final Semaphore viajeros;
	private int pisoAscensor;
	private String estado;
	private int id;
	
	public Ascensor (int capacidad, int id) {
		this.viajeros = new Semaphore (capacidad, true);
		this.id = id;
	}
	
	public void entrar(String nombre,int pisoDestino) throws InterruptedException {
        System.out.println(nombre + " llega al ascensor "+this.id);
        
        if (viajeros.availablePermits()==0) {
        	System.out.println("Ascensor "+id+" lleno. "+nombre+" esperando.");
        }
        
        viajeros.acquire();
        if (pisoAscensor>pisoDestino) {
        	System.out.println(nombre + " sube hasta el piso " + pisoDestino);
        }else {
        	System.out.println(nombre + " baja hasta el piso " + pisoDestino);
        }
        
    }
	
	public void salir(String nombre) {
		System.out.println(nombre+" se baja del ascensor");
		viajeros.release();
	}
	
	public int getId() {
		return this.id;
	}
	
	

}
