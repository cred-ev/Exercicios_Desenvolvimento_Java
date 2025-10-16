import java.util.Scanner;

public class Exe6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r ,Area;
        System.out.println("Digite o raio do círculo:");
        r = sc.nextDouble();
        Area = Math.PI*r*r;
        System.out.printf("Area: %.3f",Area);
        sc.close();
    }
}
