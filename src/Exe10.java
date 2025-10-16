import java.util.Locale;
import java.util.Scanner;

public class Exe10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(new Locale("pt", "BR"));
        int Segundos, horas = 0, minutos = 0;
        System.out.println("Digite um período em segundos: ");
        Segundos = sc.nextInt();
        while(Segundos>=60){
            minutos +=1;
            Segundos -=60;
            if(minutos >=60){
                horas +=1;
                minutos -=60;
            }
            else{
                continue;
            }
        }

        System.out.printf("[%d:%d:%d]",horas,minutos,Segundos);
        sc.close();
    }
}
