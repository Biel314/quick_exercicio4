package controller;

import libQuick.Quick;

public class ordenarController {
	Quick quick = new Quick();
	
	public ordenarController() {
		super();
	}
	
	public void ordenando(int[] arr, int inicio, int fim) {
	
		double tInicial = System.nanoTime();
		quick.sort(arr, inicio, fim);
		double tFinal = System.nanoTime();
		
		double tTotal = tFinal - tInicial;
		
		tTotal = (tTotal / Math.pow(10, 9));
		
		System.out.println("Quick = " + tTotal +"s. ");
		
		for(int i : arr) {
			System.out.print(i + " ");
		}
		
		System.out.println("\n");
	}


}
