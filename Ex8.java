import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int sim = 0;
        int nao = 0;
        int opcao;

        System.out.println("Aula na quarta-feira de cinzas? (1-Sim / 2-Não / 0-Sair)");

        do {
            System.out.print("Voto: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                sim++;
            } else if (opcao == 2) {
                nao++;
            } else if (opcao != 0) {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        System.out.println("\n--- RESULTADO ---");
        System.out.println("Sim: " + sim);
        System.out.println("Não: " + nao);
        System.out.println("Total: " + (sim + nao));
        
        sc.close();
    }
}