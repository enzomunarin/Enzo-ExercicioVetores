import java.util.Scanner;
//Exercício 6: Enzo Munarin
public class Main {
    public static void main(String[] args) {
        int[] A = new int[4];
        int[] B = new int[7];
        int[] C = new int[A.length + B.length];
        Scanner entrada = new Scanner(System.in);


        System.out.println("Digite os 4 elementos do vetor A:");
        for (int i = 0; i < A.length; i++) {
            System.out.print("A[" + i + "]: ");
            A[i] = entrada.nextInt();
        }


        System.out.println("\nDigite os 7 elementos do vetor B:");
        for (int i = 0; i < B.length; i++) {
            System.out.print("B[" + i + "]: ");
            B[i] = entrada.nextInt();
        }


        for (int i = 0; i < A.length; i++) {
            C[i] = A[i];
        }
        for (int i = 0; i < B.length; i++) {
            C[A.length + i] = B[i];
        }


        System.out.println("\nElementos do vetor C (junção de A e B):");
        for (int i = 0; i < C.length; i++) {
            System.out.println("C[" + i + "] = " + C[i]);
        }

        entrada.close();
    }
}
