// Exercicio 6: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int codigo;
        int candidato1 = 0;
        int candidato2 = 0;
        int candidato3 = 0;
        int candidato4 = 0;
        int votoNulo = 0;
        int votoEmBranco = 0;

        Scanner leitura = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o código do candidato da " + i + "º pessoa: ");
            codigo = leitura.nextInt();

            switch (codigo) {
                case 1:
                    candidato1++;
                    break;
                case 2:
                    candidato2++;
                    break;
                case 3:
                    candidato3++;
                    break;
                case 4:
                    candidato4++;
                    break;
                case 5:
                    votoNulo++;
                    break;
                case 6:
                    votoEmBranco++;
                    break;
                default:
                    System.out.println("Código inválido");
                    i--;
            }
        }

        int totalVotos = 10;

        double percentualNulos = (votoNulo * 100.0) / totalVotos;
        double percentualBrancos = (votoEmBranco * 100.0) / totalVotos;

        System.out.println("\nRESULTADO:");
        System.out.println("Candidato 1: " + candidato1 + " votos");
        System.out.println("Candidato 2: " + candidato2 + " votos");
        System.out.println("Candidato 3: " + candidato3 + " votos");
        System.out.println("Candidato 4: " + candidato4 + " votos");

        System.out.println("Votos nulos: " + votoNulo);
        System.out.println("Votos em branco: " + votoEmBranco);

        System.out.println("Percentual de votos nulos: " + percentualNulos + "%");
        System.out.println("Percentual de votos em branco: " + percentualBrancos + "%");

        leitura.close();
    }
}