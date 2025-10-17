package examen;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num;
		int contPar=0;
		int contImpar=0;
		int sumPar=0;
		int sumImpar=0;
		do {
			System.out.println("Introduzca un número entero:");
			num = sc.nextInt();
			
			if(num%2==0){
				contPar++;
				sumPar+=num;
			}else{
				contImpar++;
				sumImpar+=num;
			}
		}while(contPar+contImpar<10);
		
		System.out.printf("Hay un total de %d números pares y %d números impares\n", contPar, contImpar);
		System.out.printf("La suma es de %d para los números pares y de %d para los números impares\n", sumPar, sumImpar);
		System.out.printf("La sumna total de los números es de %d\n", sumImpar+sumPar);
		
		sc.close();
	}

}
