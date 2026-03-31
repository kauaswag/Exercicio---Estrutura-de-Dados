import java.util.*;

public class Loteria {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[10];
        int[][] apostas = new int[10][4];
        
        for (int i = 0; i < 10; i++) {
            System.out.print("Nome: ");
            nomes[i] = sc.nextLine();

            for (int j = 0; j < 4; j++) {
                apostas[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }

        Random r = new Random();
        int[] sorteio = new int[3];

        System.out.print("Sorteados: ");
        for (int i = 0; i < 3; i++) {
            sorteio[i] = r.nextInt(10);
            System.out.print(sorteio[i] + " ");
        }
        String[] ganhadores = new String[10];
        int qtd = 0;

        for (int i = 0; i < 10; i++) {
            int acertos = 0;

            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 3; k++) {
                    if (apostas[i][j] == sorteio[k]) {
                        acertos++;
                        break;
                    }
                }
            }

            if (acertos >= 2) {
                ganhadores[qtd] = nomes[i];
                qtd++;
            }
        }
        for (int i = 0; i < qtd - 1; i++) {
            for (int j = 0; j < qtd - 1 - i; j++) {
                if (ganhadores[j].compareTo(ganhadores[j + 1]) > 0) {
                    String temp = ganhadores[j];
                    ganhadores[j] = ganhadores[j + 1];
                    ganhadores[j + 1] = temp;
                }
            }
        }
        if (qtd == 0) {
            System.out.println("Ninguém ganhou");
        } else {
            double premio = 1000000.0 / qtd;

            System.out.println("Ganhadores: ");
            for (int i = 0; i < qtd; i++) {
                System.out.println(ganhadores[i] + " - R$ " + premio);
            }
        }

        sc.close();
    }
}