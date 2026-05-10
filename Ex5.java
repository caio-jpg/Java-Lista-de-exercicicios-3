import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        long fat = 1;
        System.out.print(a + "! = ");
        for (int i = a; i >= 1; i--) {
            fat *= i;
            System.out.print(i + (i > 1 ? " * " : ""));
        }
        System.out.println(" = " + fat);
        sc.close();
    }
}