import java.util.Scanner;

// Exercicio 3 : Thiago Barbosa De Oliveira

public class Main {
    public static void main(String[] args) {
        int finalSequencia;
        String sequenciaFinal = "";
        Scanner leitura = new Scanner(System.in);
        System.out.print("Digite um número final para a sequência: ");
        finalSequencia = leitura.nextInt();

        for (int i = 1; i <= finalSequencia; i++) {
            sequenciaFinal += " " + i;
        }

        System.out.println("Sua sequência: " + sequenciaFinal);

        leitura.close();
    }
}