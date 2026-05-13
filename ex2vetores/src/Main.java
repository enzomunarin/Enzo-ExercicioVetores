import java.util.Scanner;
//Exercício 2: Enzo Munarin
public class Main {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        Scanner entrada = new Scanner(System.in);


        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }


        System.out.println("\nNúmeros pares:");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println("Número " + numeros[i]);
            }
        }

        
        System.out.println("\nNúmeros ímpares:");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.println("Número " + numeros[i]);
            }
        }

        entrada.close();
    }
}
