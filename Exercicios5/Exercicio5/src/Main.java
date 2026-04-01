import java.util.Scanner;

// Exercicio 5: Thiago Barbosa De Oliveira
public class Main {
    public static void main(String[] args) {
        double nota1, nota2;
        int contadorAprovados = 0;
        int contadorExame = 0;
        int contadorReprovados = 0;
        double somaNotas = 0;

        Scanner leitura = new Scanner(System.in);

        for (int i = 1; i <= 6; i++) {
            System.out.print("Digite a primeira nota do " + i + "º aluno(a): ");
            nota1 = leitura.nextDouble();

            System.out.print("Digite a segunda nota do " + i + "º aluno(a): ");
            nota2 = leitura.nextDouble();

            double mediaAluno = (nota1 + nota2) / 2;
            System.out.println("Média do aluno: " + mediaAluno);

            somaNotas += mediaAluno;

            if (mediaAluno <= 3) {
                System.out.println("REPROVADO");
                contadorReprovados++;
            } else if (mediaAluno < 7) {
                System.out.println("EXAME");
                contadorExame++;
            } else {
                System.out.println("APROVADO");
                contadorAprovados++;
            }

            System.out.println(); // espaço
        }

        double mediaClasse = somaNotas / 6;

        System.out.println("Total de aprovados: " + contadorAprovados);
        System.out.println("Total de exame: " + contadorExame);
        System.out.println("Total de reprovados: " + contadorReprovados);
        System.out.println("Média da classe: " + mediaClasse);

        leitura.close();
    }
}