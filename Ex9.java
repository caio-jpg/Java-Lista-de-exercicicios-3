import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String resposta;

        do {
            
            
            System.out.print("Digite o primeiro número: ");
            double num1 = sc.nextDouble();
            
            System.out.print("Digite o segundo número: ");
            double num2 = sc.nextDouble();

            
            System.out.println("\nResultados:");
            System.out.println("Soma: " + (num1 + num2));
            System.out.println("Subtração: " + (num1 - num2));
            System.out.println("Multiplicação: " + (num1 * num2));

            
            if (num2 != 0) {
                System.out.println("Divisão: " + (num1 / num2));
            } else {
                System.out.println("Divisão: Erro (não é possível dividir por zero)");
            }

            
            System.out.print("\nDeseja continuar? (Digite 'não' para encerrar): ");
            resposta = sc.next();

        } while (!resposta.equalsIgnoreCase("não") && !resposta.equalsIgnoreCase("nao"));

        System.out.println("Programa encerrado");
        sc.close();
    }
}