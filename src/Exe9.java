import java.util.Scanner;

public class Exe9 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double x, y, z,Area;
    System.out.println("Digite um valor x:");
    x = sc.nextDouble();
    System.out.println("Digite um valor y: ");
    y = sc.nextDouble();
    System.out.println("Digite um valor z: ");
    z = sc.nextDouble();
    Area = x*x;
    System.out.println("A Area do quadrado de lado x é: "+Area);
    Area = (x*y)/2;
    System.out.println("A Area do triângulo retângulo de base x, e altura y é: "+Area);
    if(x<y){
        Area = ((y-x)*z)/2 + (z*x);
        System.out.printf("A Area do trapézio de base maior = a %.2f, base menor = %.2f, e altura %.2f, é: %.2f",y,x,z, Area);
    }
    else if(y==x){
        Area = x*z;

        System.out.printf("Não há trapézio se as bases são iguais, mas, a área do quadrilátero é: %.2f",Area);
    }
    else{
        Area = ((x-y)*z)/2 + (z*y);
        System.out.printf("A Area do trapézio de base maior = a %.2f, base menor = %.2f, e altura %.2f, é: %.2f",x,y,z,Area);
    }
    sc.close();

}
}
