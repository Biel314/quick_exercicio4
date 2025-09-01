package view;

import controller.ordenarController;

public class main {

	public static void main(String[] args) {
		ordenarController ordenar = new ordenarController();
		
		int[] arr1 = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
		int[] arr2 = {44, 43, 42, 41, 40, 39, 38};
		int[] arr3 = {31, 32, 33, 34, 99, 98, 97, 96};
		
		int fim1 = arr1.length - 1;
		ordenar.ordenando(arr1, 0, fim1);
		
		int fim2 = arr2.length - 1;
		ordenar.ordenando(arr2, 0, fim2);
		
		int fim3 = arr3.length - 1;
		ordenar.ordenando(arr3, 0, fim3);
	}

}
