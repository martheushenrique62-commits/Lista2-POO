import java.util.Scanner;
public class exercicio3 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        double v, Vvenda;

        System.out.println("## Calculo do valor da venda ##");

        System.out.println("Informe o valor da compra: ");
        v = entrada.nextDouble();

        if(v < 0){
            System.out.println("Número inválido. Tente novamente: ");
            v = entrada.nextDouble();

        }if(v < 10){
            Vvenda = v + (v * 0.70);
            System.out.println("O valor da venda é de: " + Vvenda + "lucro de 70% ");

        } if(v >= 10 && v < 30){
            Vvenda = v + (v * 0.50);
            System.out.println("O valor da venda é de: " + Vvenda + " lucro de 50% ");

        }if(v >= 30 && v < 50){
            Vvenda = v + (v * 0.40);
            System.out.println("O valor da venda é de: " + Vvenda + " lucro de 40% ");

        } else {
            Vvenda = v + (v * 0.30);
            System.out.println("O valor da venda é de: " + Vvenda + " lucro de 30% ");
        }
    }
}
