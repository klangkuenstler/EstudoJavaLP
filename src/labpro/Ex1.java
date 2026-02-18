package labpro;
import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // ler N positivo
        do {
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("entrada inválida");
            }
        } while (n <= 0);

        System.out.println("entrada válida");

        // garantir que começamos num ímpar
        if (n % 2 == 0) {
            n = n + 1; // próximo ímpar
        }

        // imprimir ímpares até 30
        while (n <= 30) {
            System.out.println(n);
            n = n + 2; // próximo ímpar
        }

        sc.close();
    }
}

