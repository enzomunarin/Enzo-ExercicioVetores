import java.util.Scanner;
//Exercício 4: Enzo Munarin
public class Main {
    public static void main(String[] args) {
        int[] A = new int[5];
        int[] B = new int[5];
        Scanner entrada = new Scanner(System.in);


        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o elemento " + (i + 1) + " do vetor A: ");
            A[i] = entrada.nextInt();
            B[i] = A[i] * 3;
        }


        System.out.println("\nElementos do vetor B:");
        for (int i = 0; i < 5; i++) {
            System.out.println("B[" + i + "] = " + B[i]);
        }

        entrada.close();
    }
}
