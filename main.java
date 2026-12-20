import java.util.Scanner;
import java.util.Arrays;

public class GerenciadorTurma {
    public static void main(String[] args) {

        double medias[] = new double[50];
        String nomes[] = new String[50];

        double primeiraAv;
        double segundaAv;
        double avFinal;
        double trabalho;
        double maiorMedia = 0;
        double exameEspecial = 0;
        double media = 0;
        double menorNota;

        String nome;
        String melhorAluno = "";

        Scanner teclado = new Scanner(System.in);

        int quantidade = 0;

        for (int aux = 0; aux < nomes.length; aux++) {

            System.out.println("Informe o nome do aluno (Ou 'X' para encerrar):");
            nome = teclado.nextLine().toUpperCase();

            if (nome.equals("X")) {
                break;
            }

            nomes[aux] = nome;

            do {
                System.out.println("Informe a nota da avaliação 01:");
                primeiraAv = teclado.nextDouble();
                teclado.nextLine();

                if (primeiraAv < 0 || primeiraAv > 30) {
                    System.out.println("Valor inválido! Tente novamente.");
                }

            } while (primeiraAv < 0 || primeiraAv > 30);

            do {
                System.out.println("Informe a nota da segunda avaliação:");
                segundaAv = teclado.nextDouble();
                teclado.nextLine();

                if (segundaAv < 0 || segundaAv > 30) {
                    System.out.println("Valor inválido! Tente novamente.");
                }

            } while (segundaAv < 0 || segundaAv > 30);

            do {
                System.out.println("Informe a nota da avaliação final:");
                avFinal = teclado.nextDouble();
                teclado.nextLine();

                if (avFinal < 0 || avFinal > 30) {
                    System.out.println("Valor inválido! Tente novamente.");
                }

            } while (avFinal < 0 || avFinal > 30);

            do {
                System.out.println("Informe a nota do trabalho integrado:");
                trabalho = teclado.nextDouble();
                teclado.nextLine();

                if (trabalho < 0 || trabalho > 10) {
                    System.out.println("Valor inválido! Tente novamente.");
                }

            } while (trabalho < 0 || trabalho > 10);

            media = primeiraAv + segundaAv + avFinal + trabalho;
            medias[aux] = media;
            quantidade++;

            menorNota = Math.min(primeiraAv,
                        Math.min(segundaAv, avFinal));

            if (media < 65) {

                exameEspecial = 65 - (media - menorNota);

                System.out.println("Aluno está no Exame Especial.");
                System.out.println("Nota necessária para aprovação no Exame: "
                        + exameEspecial);

            }

            if (medias[aux] > maiorMedia) {
                maiorMedia = medias[aux];
                melhorAluno = nomes[aux];
            }

        }

        System.out.println("\nNomes dos alunos:");
        System.out.println(Arrays.toString(Arrays.copyOf(nomes, quantidade)));

        System.out.println("\nNotas finais da turma:");
        System.out.println(Arrays.toString(Arrays.copyOf(medias, quantidade)));

        System.out.println("\nMaior nota: " + maiorMedia);
        System.out.println("Nome do aluno com a maior nota: " + melhorAluno);

        teclado.close();

    }
}