package Paquete;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		////
			Scanner sc = new Scanner(System.in);
			int nFil, nCol;
			
			System.out.print("Ingresa el numero de filas: ");
			nFil = sc.nextInt();
			System.out.print("Ingresa el numero de columnas: ");
			nCol = sc.nextInt();
			
			int[][] matriz = new int[nFil][nCol];
			
			for(int i = 0; i < matriz.length; i++) {
				for(int j = 0; j < matriz[0].length; j++) {
					if(i == 0 || i == matriz.length-1) {
						matriz[i][j] = 1;
						
					}else if(j == 0 || j == matriz[0].length-1) {
						matriz[i][j] = 1;
						
					}else {
						matriz[i][j] = 0;
					}
				}
			}
			
			//Mostramos la matriz
			System.out.println();
			for(int i = 0; i < matriz.length; i++) {
				for(int j = 0; j < matriz[0].length; j++) {
					System.out.print("[" + matriz[i][j] + "]");
				}
				System.out.println();
			}
		////
	}
}
