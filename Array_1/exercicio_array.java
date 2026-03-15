package Array_1;
import java.util.Scanner;

public class exercicio_array {

	public static void main(String[] args) {
		//imprimeArray();
		//alimentarArray();
		//contrario();
		//media();
		//multi();
	}
	
	public static void imprimeArray() {
		int[] numeros = {5, 6, 85, 25, 47, 69};
		
		for(int i = 0; i < numeros.length; i++) {
			System.out.println(numeros[i]);
		}
	}
	
	public static void alimentarArray() {
		Scanner entrada = new Scanner(System.in);
		
		int[] numeros = new int[5];
		
		for(int i = 0; i < numeros.length; i++) {
			System.out.print("Digite um numero: ");
			numeros[i] = entrada.nextInt();
		}
		for(int a = 0; a < numeros.length; a++ ) {
			System.out.println(a+1 + "º numero: " + numeros[a]);
		}
		
		entrada.close();
	}
	
	public static void contrario() {
		int[] numeros = {10 , 20, 30, 40, 50, 60};
		
		for(int i = numeros.length -1; i >= 0 ; i--) {
			System.out.println(i+1 + "º numero: " + numeros[i]);
		}
	}
	
	public static void media() {
		Scanner entrada = new Scanner(System.in);
		
		int[] numeros = new int[5];
		double media = 0;
		
		for(int i = 0; i < numeros.length; i++) {
			System.out.println("Digite um numero: ");
			numeros[i] = entrada.nextInt();
			media += numeros[i]; 
		}
		System.out.println("A media dos numeros digitados é: " + media/numeros.length);
		entrada.hashCode();		
	}
	
	public static void multi() {
		Scanner entrada = new Scanner(System.in);
		int[] numeros = {5, 8, 6, 9, 3};
		
		System.out.println("Digite um numero: ");
		int num = entrada.nextInt();
		
		for(int i = 0; i < numeros.length; i++) {
			numeros[i] *= num;
			System.out.println(numeros[i]/num + " x " + num + " = " + numeros[i]);
		}
		
		entrada.close();
	}

}
