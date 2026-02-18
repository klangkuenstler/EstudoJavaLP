package labpro;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduza um numero inteiro: ");
        int num = sc.nextInt();

        // Verificação
        if (num > 0) {
            System.out.println(num + " é maior que zero");
        } else if (num < 0) {
            System.out.println(num + " é menor que zero");
        } else {
            System.out.println(num + " é igual a zero");
        }

        sc.close();
    }
}

