import java.util.Scanner;
public class exercicio8 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int cod;
        double x, y, resultado=0;
        boolean valido = true;

        System.out.println("Digite um código: (de 1 até 4)");
        cod = entrada.nextInt();

        while(cod < 1 || cod > 4){
            System.out.println("Código inválido: Digite um código: (de 1 até 4)");
            cod = entrada.nextInt();
        }
        System.out.println("Digite o valor de x: ");
        x = entrada.nextDouble();

        System.out.println("Digite o valor para y: ");
        y = entrada.nextDouble();

        System.out.println("\n--- Resolução ---");

        switch (cod) {
            case 1:
                // f(x, y) = √x³ + (x(2y − x)) / y²
                System.out.println("Fórmula: f(x,y) = √x³ + (x(2y - x)) / y²");
                if (x < 0 || y == 0) {
                    valido = false;
                    System.out.println("Erro: valores inválidos (raiz negativa ou divisão por zero).");
                } else {
                    double raiz = Math.sqrt(Math.pow(x, 3));
                    double numerador = x * (2 * y - x);
                    double denominador = Math.pow(y, 2);
                    double fracao = numerador / denominador;

                    System.out.println("Passo 1: √x³ = √(" + x + "³) = " + raiz);
                    System.out.println("Passo 2: Numerador = x(2y - x) = " + x + " * (2*" + y + " - " + x + ") = " + numerador);
                    System.out.println("Passo 3: Denominador = y² = " + y + "² = " + denominador);
                    System.out.println("Passo 4: Fração = Numerador / Denominador = " + numerador + " / " + denominador + " = " + fracao);

                    resultado = raiz + fracao;
                }
                break;

            case 2:
                // f(x, y) = √(x³ + y³) + (x³ − y³) / (x * y)
                System.out.println("Fórmula: f(x,y) = √(x³ + y³) + (x³ − y³) / (x * y)");
                if (x * y == 0 || (x * x * x + y * y * y) < 0) {
                    valido = false;
                    System.out.println("Erro: divisão por zero ou raiz de número negativo.");
                } else {
                    double raiz = Math.sqrt(Math.pow(x, 3) + Math.pow(y, 3));
                    double numerador = Math.pow(x, 3) - Math.pow(y, 3);
                    double denominador = x * y;
                    double fracao = numerador / denominador;

                    System.out.println("Passo 1: x³ + y³ = " + Math.pow(x, 3) + " + " + Math.pow(y, 3));
                    System.out.println("Passo 2: √(x³ + y³) = " + raiz);
                    System.out.println("Passo 3: Numerador = x³ - y³ = " + numerador);
                    System.out.println("Passo 4: Denominador = x * y = " + denominador);
                    System.out.println("Passo 5: Fração = Numerador / Denominador = " + fracao);

                    resultado = raiz + fracao;
                }
                break;

            case 3:
                // f(x, y) = 2x + √x * y
                System.out.println("Fórmula: f(x,y) = 2x + √x * y");
                if (x < 0) {
                    valido = false;
                    System.out.println("Erro: raiz de número negativo.");
                } else {
                    double parte1 = 2 * x;
                    double parte2 = Math.sqrt(x) * y;

                    System.out.println("Passo 1: 2x = 2 * " + x + " = " + parte1);
                    System.out.println("Passo 2: √x * y = √" + x + " * " + y + " = " + parte2);

                    resultado = parte1 + parte2;
                }
                break;

            case 4:
                // f(x, y) = sin(x) + cos(y)
                System.out.println("Fórmula: f(x,y) = sin(x) + cos(y)");

                double parte1 = Math.sin(x);
                double parte2 = Math.cos(y);

                System.out.println("Passo 1: sin(" + x + ") = " + parte1);
                System.out.println("Passo 2: cos(" + y + ") = " + parte2);

                resultado = parte1 + parte2;
                break;

            default:
                valido = false;
                System.out.println("Código inválido!");
                break;
        }

        if (valido) {
            System.out.println("\nResultado final: f(" + x + ", " + y + ") = " + resultado);
        }
    }
}

