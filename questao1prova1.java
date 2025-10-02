import java.util.Scanner;

public class questao1prova1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];

        // Entrada das 8 notas
        System.out.println("Digite as 8 notas do ano (duas por bimestre):");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Cálculo das médias semestrais
        double media1Semestre = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double media2Semestre = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Cálculo da média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Saída formatada
        System.out.println("\nPráticas\n");

        System.out.printf("1º Bimestre: %.1f\n", mediasBimestrais[0]);
        System.out.printf("2º Bimestre: %.1f\n", mediasBimestrais[1]);
        System.out.printf("1º Semestre: %.1f\n", media1Semestre);
        System.out.println("----------------------------");

        System.out.printf("3º Bimestre: %.1f\n", mediasBimestrais[2]);
        System.out.printf("4º Bimestre: %.1f\n", mediasBimestrais[3]);
        System.out.printf("2º Semestre: %.1f\n", media2Semestre);
        System.out.println("----------------------------");

        System.out.printf("Média Final: %.1f\n", mediaFinal);

        scanner.close();
    }
}
