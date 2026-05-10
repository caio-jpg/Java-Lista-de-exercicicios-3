import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String senha = "";
        while (!senha.equals("naodigo")) {
            System.out.println("Você não sabe a senha! =P");
            senha = sc.next();
        }
        sc.close();
    }
}