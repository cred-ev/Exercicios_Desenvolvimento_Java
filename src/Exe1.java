import java.util.Scanner;

public class Exe1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b , r;
        System.out.println("Digite a largura do terreno: ");
        a = sc.nextDouble();
        System.out.println("Digite o comprimento do terreno: ");
        b = sc.nextDouble();
        r = a*b;
        System.out.println("O valor do metro quadrado é 200,00 R$, e a area do tereno é "+r);
        System.out.println("O valor total a ser pago na compra é de: "+(r*200));

    sc.close();

    }
}
