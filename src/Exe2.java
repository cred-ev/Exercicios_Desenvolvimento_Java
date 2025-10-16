import java.util.Scanner;
import java.lang.Math;
public class Exe2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x, y ,Area,Perimetro,Diagonal;
        System.out.println("Digite a largura do quadrilátero");
        x = sc.nextDouble();
        System.out.println("Digite o comprimento do quadrilátero ");
        y = sc.nextDouble();
        Area = x*y;
        Perimetro = 2*(x+y);
        Diagonal = Math.sqrt((x*x)+(y*y));
        System.out.printf("Area: %.1f, perímetro: %.1f, diagonal: %.2f",Area,Perimetro,Diagonal);
    sc.close();
    }
}
