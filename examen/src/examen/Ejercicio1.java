package examen;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int contIn=0;
		int contSuf=0;
		int contBi=0;
		int contNot=0;
		int contSob=0;
		int nota;
		Scanner sc = new Scanner(System.in);
		for(int i=1; i<=10 ;i++){
				System.out.println("Introduzca una nota entera del 0 al 10:");
				nota = sc.nextInt();
			while(nota<0 || nota>10){
				System.out.println("ERROR, introduzca una nota entera del 0 al 10:");
				nota = sc.nextInt();
			}
			
			switch(nota){
				case 0,1,2,3,4:
					contIn++;
				break;
				case 5:
					contSuf++;
				break;
				case 6:
					contBi++;
				break;
				case 7,8:
					contNot++;
				break;
				case 9,10:
					contSob++;
				break;
			}		
			
		}
		
		System.out.printf("Hay un total de %d alumno/s con insuficiente\n", contIn);
		System.out.printf("Hay un total de %d alumno/s con suficiente\n", contSuf);
		System.out.printf("Hay un total de %d alumno/s con bien\n", contBi);
		System.out.printf("Hay un total de %d alumno/s con notable\n", contNot);
		System.out.printf("Hay un total de %d alumno/s con sobresaliente\n", contSob);
	
		sc.close();
	}
}

