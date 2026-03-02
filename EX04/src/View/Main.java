package View;

import java.util.Scanner;
import Controller.Binario;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;

        // Validação (0 até 2000)
        do {
            System.out.print("Digite um número inteiro entre 0 e 2000: ");
            numero = sc.nextInt();

            if (numero < 0 || numero > 2000) {
                System.out.println("Valor inválido!");
            }

        } while (numero < 0 || numero > 2000);

        Binario controller = new Binario();

        String resultado = controller.converterParaBinario(numero);

        System.out.println("Número em binário: " + resultado);

        sc.close();
    }
}