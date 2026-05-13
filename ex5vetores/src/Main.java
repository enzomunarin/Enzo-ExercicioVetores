import java.util.Scanner;
//Exercício 5: Enzo Munarin
public class Main {
    public static void main(String[] args) {
        int[] A = new int[5];
        int[] B = new int[5];
        int[] C = new int[5];
        Scanner entrada = new Scanner(System.in);


        System.out.println("Digite os 5 elementos do vetor A:");
        for (int i = 0; i < 5; i++) {
            System.out.print("A[" + i + "]: ");
            A[i] = entrada.nextInt();
        }


        System.out.println("\nDigite os 5 elementos do vetor B:");
        for (int i = 0; i < 5; i++) {
            System.out.print("B[" + i + "]: ");
            B[i] = entrada.nextInt();
        }


        for (int i = 0; i < 5; i++) {
            C[i] = A[i] - B[i];
        }


        System.out.println("\nElementos do vetor C (A - B):");
        for (int i = 0; i < 5; i++) {
            System.out.println("C[" + i + "] = " + C[i]);
        }

        entrada.close();
    }
}
