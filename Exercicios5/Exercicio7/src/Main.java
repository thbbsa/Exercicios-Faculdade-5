import java.util.Scanner;

// Exercicio 7: Thiago Barbosa De Oliveira

public class Main {
    public static void main(String[] args) {
        int idade;
        double altura, peso;
        int contadorIdadeMaisCinquenta = 0;
        int contadorPesoMenosQuarenta = 0;
        int contadorIdade10a20 = 0;
        double somaAltura = 0;

        Scanner leitura = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite a sua idade " + i + "ª pessoa: ");
            idade = leitura.nextInt();
            System.out.print("Digite a sua altura " + i + "ª pessoa: ");
            altura = Double.parseDouble(leitura.next().replace(',', '.'));
            System.out.print("Digite o seu peso " + i + "ª pessoa: ");
            peso = leitura.nextDouble();

            if (idade > 50) {
                contadorIdadeMaisCinquenta++;
            }

            if (idade >= 10 && idade <= 20) {
                somaAltura += altura;
                contadorIdade10a20++;
            }

            if (peso < 40) {
                contadorPesoMenosQuarenta++;
            }
        }

        double mediaAltura = somaAltura / contadorIdade10a20;
        double porcentagemPessoasPesoInferior = (contadorPesoMenosQuarenta * 100.0) / 10;


        System.out.println("Pessoas com mais de 50 anos: " + contadorIdadeMaisCinquenta);
        System.out.println("Média das alturas (10 a 20 anos): " + mediaAltura);
        System.out.println("Porcentagem com peso < 40kg: " + porcentagemPessoasPesoInferior + "%");


        leitura.close();
    }
}