
//Exercício 1: Enzo Munarin
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        Scanner entrada = new Scanner(System.in);


        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }


        System.out.println("\nNúmeros digitados:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Número " + (i + 1) + " -> " + numeros[i]);
        }

        entrada.close();
    }
}