import java.util.Scanner;

public class Exe7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int HorasTrabalhadas;
        double ValorDaHora, TotalAReceber;
        String NomeFuncionario;
        System.out.println("Nome funcionário: ");
        NomeFuncionario = sc.next();
        System.out.println("Pagamento p/ hora: ");
        ValorDaHora = sc.nextDouble();
        System.out.println("Horas trabalhadas: ");
        HorasTrabalhadas = sc.nextInt();
        TotalAReceber = (ValorDaHora * HorasTrabalhadas);
        System.out.println("Funcionário(a): "+NomeFuncionario);
        System.out.println("Horas Trabalhadas: "+HorasTrabalhadas);
        System.out.println("Valor p/ Hora: "+ValorDaHora);
        System.out.println("Total a receber: "+TotalAReceber);
        sc.close();
    }
}
