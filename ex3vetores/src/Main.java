import java.util.Scanner;
//Exercício 3: Enzo Munarin
public class Main {
    public static void main(String[] args) {
        String[] nomes = new String[5];
        Scanner entrada = new Scanner(System.in);


        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome " + (i + 1) + ": ");
            nomes[i] = entrada.nextLine();
        }


        System.out.println("\nNomes do último para o primeiro:");
        for (int i = 4; i >= 0; i--) {
            System.out.println(nomes[i]);
        }


        System.out.println("\nPrimeiro nome armazenado: " + nomes[0]);
        System.out.println("Último nome armazenado: " + nomes[4]);

        entrada.close();
    }
}
