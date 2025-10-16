import java.util.Scanner;

public class Exe4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x, y, Resultado;
        System.out.println("Valor 1:");
        x = sc.nextDouble();
        System.out.println("Valor 2:");
        y = sc.nextDouble();
        Resultado = x+y;
        System.out.printf("A soma dos valores é igual a "+Resultado);
    sc.close();
    }
}
