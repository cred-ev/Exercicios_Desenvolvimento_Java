import java.util.Scanner;

public class Exe3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b , r;
        String nome1, nome2;
        System.out.println("Qual é o seu nome?");
        nome1 = sc.next();
        System.out.println("E a qual é a sua idade, "+nome1+"?");
        a = sc.nextDouble();
        System.out.println("Qual é o nome do seu amigo?");
        nome2 = sc.next();
        System.out.println("E a idade dele?");
        b = sc.nextDouble();
        r = (a+b)/2;
        System.out.printf("A idade média de vocês dois é %.2f",r);

    sc.close();
    }
}
