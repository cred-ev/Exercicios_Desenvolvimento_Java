import java.util.Scanner;
import java.util.Locale;
public class Exe8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(new Locale("pt", "BR"));
        double DistanciaPercorrida, Combustivel, Resultado;
        System.out.println("Quilometros Rodados:");
        DistanciaPercorrida = sc.nextDouble();
        System.out.println("Combustível Gasto:");
        Combustivel = sc.nextDouble();
        Resultado = DistanciaPercorrida/Combustivel;
        System.out.printf("A distância percorrida foi %.2fkm e o carro teve rendimento de %.2f km por litro de combustível.",DistanciaPercorrida, Resultado);
        sc.close();
    }
}
