// Exercicio 4: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int idade;
        double altura;

        double somaAltura = 0;
        int contadorAltura = 0;
        Scanner leitura = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.print("Pessoa " + i + " - Digite sua idade: ");
            idade = leitura.nextInt();

            System.out.print("Pessoa " + i + " - Digite sua altura: ");
            altura = Double.parseDouble(leitura.next().replace(",", "."));

            if (idade > 50) {
                somaAltura += altura;
                contadorAltura++;
            }
        }

        if (contadorAltura > 0) {
            double mediaAltura = somaAltura / contadorAltura;
            System.out.printf("A média das alturas das pessoas com mais de 50 anos é %.2f%n", mediaAltura);
        } else {
            System.out.println("Não há pessoas com mais de 50 anos.");
        }

        leitura.close();
    }
}