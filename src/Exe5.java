import java.util.Scanner;

public class Exe5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int qnt;
        double preco, dinheiro, troco;
        System.out.println("Produtos no carrinho: ");
        qnt = sc.nextInt();
        System.out.println("Preço unitário: ");
        preco = sc.nextDouble();
        System.out.println("Dinheiro recebido:");
        dinheiro = sc.nextDouble();

        if(dinheiro < preco*qnt){
            double falta = preco*qnt-dinheiro;
            System.out.printf("Dinheiro insuficiente! faltam %.2fR$",falta);
        }
        else {
            troco = dinheiro-preco*qnt;
            System.out.printf("O troco será: %.2f",troco);

        }
    }
}
