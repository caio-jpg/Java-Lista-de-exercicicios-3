import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maior = 0;
        for (int i = 0; i < 10; i++) {
            int idade = sc.nextInt();
            if (idade > maior) maior = idade;
        }
        System.out.println("Maior idade: " + maior);
        sc.close();
    }
}