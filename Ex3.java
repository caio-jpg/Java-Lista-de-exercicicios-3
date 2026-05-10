import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double soma = 0;
        for (int i = 0; i < 10; i++) {
            soma += sc.nextDouble();
        }
        System.out.println(soma / 10);

        sc.close();
    }
}