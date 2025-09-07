import java.util.Scanner;
public class exercicio17{
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int totalPedido = 0, preco, cod, qtd;
        double res;

        do{

        System.out.println("## Lanchonete ##");

        System.out.println("Insire o código do produto: (ou 0 para encerrar o pedido.)");
        System.out.println("(1) Cachorro quente - R$ 1.50");
        System.out.println("(2) Hamburger - R$ 2.00");
        System.out.println("(3) Cheeseburger - R$ 2.50");
        System.out.println("(4) Eggcheeseburger - R$ 3.00");
        System.out.println("(5) Refrigerante - R$ 1.50");
        cod = entrada.nextInt();

        if (cod == 0) {
            break;
        }

        System.out.print("Quantidade: ");
        qtd = entrada.nextInt();

        switch (cod) {
            case 1: preco = (int) 1.50; break;
            case 2: preco = (int) 2.00; break;
            case 3: preco = (int) 2.50; break;
            case 4: preco = (int) 3.00; break;
            case 5: preco = (int) 1.00; break;
            default:
                System.out.println("Código inválido!");
                continue; // volta para o menu
        }
        double valorProduto = preco * qtd;

        totalPedido += valorProduto;

        System.out.println("Produto: Código " + cod + " - Quantidade: " + qtd + " - Valor: R$ " + valorProduto);

    } while (cod != 0);

        System.out.println("\nTotal do pedido: R$ " + totalPedido);
        System.out.println(" Pedido encerrado.");
    }
 }