import java.util.Scanner;
public class exercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int descontoINSS = 0, descontoIR = 0;
        int matricula, qtdHorasEx;
        double salarioHoraEx = 10.0, salarioMin = 788.0;
        double salarioHorasEx, salarioBruto, salarioLiquido;

        System.out.println("## Cálculo do salário do funcionário ##");

        System.out.print("Informe a sua matrícula: ");
        matricula = entrada.nextInt();

        System.out.print("Informe a quantidade de horas extras trabalhadas: ");
        qtdHorasEx = entrada.nextInt();

        // cálculo
        salarioHorasEx = qtdHorasEx * salarioHoraEx;
        salarioBruto = (3 * salarioMin) + salarioHorasEx;

        if (salarioBruto > 1500) {
            descontoINSS = (int) (salarioBruto * 0.12);
        }
        if (salarioBruto > 2000) {
            descontoIR = (int) (salarioBruto * 0.20);
        }

        salarioLiquido = salarioBruto - (descontoINSS + descontoIR);

        // saída
        System.out.println("\nMatrícula: " + matricula);
        System.out.printf("Salário Bruto: R$ %.2f\n", salarioBruto);
        System.out.printf("Desconto INSS: R$ %.2f\n", (double) descontoINSS);
        System.out.printf("Desconto IR: R$ %.2f\n", (double) descontoIR);
        System.out.printf("Salário Líquido: R$ %.2f\n", salarioLiquido);
    }
}
