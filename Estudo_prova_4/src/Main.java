import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static double calcularSubtotal(double qtdPeixe, double precoUnit) {
        return qtdPeixe * precoUnit;
    }

    public static double calcularTotal(double[] subtotais, int qtd) {
        double total = 0.0;
        for (int i = 0; i < qtd; i++) {
            total += subtotais[i];
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            int N = input.nextInt();
            double[] subtotais = new double[N];
            int qtd = 0;
            int qtdPeixe = 0;
            boolean encerrar = false;
            double precoUnit = 0.0;

            while (!encerrar && qtd < N) {
                precoUnit = 0.0;
                int tipo = input.nextInt();

                switch (tipo) {
                    case 1:
                        precoUnit = 15.00;
                        break;

                    case 2:
                        precoUnit = 20.00;
                        break;

                    case 3:
                        precoUnit = 25.00;
                        break;

                    case 0:
                        encerrar = true;
                        break;

                    default:
                        System.out.println("TIPO INVALIDO");
                        break;
                }

                if (!encerrar && precoUnit > 0) {
                    qtdPeixe = input.nextInt();

                    if (qtdPeixe <= 0) {
                        System.out.println("QUANTIDADE INVALIDA");
                    } else {
                        subtotais[qtd] = calcularSubtotal(qtdPeixe, precoUnit);
                        qtd++;

                        double subtotalAtual = subtotais[qtd - 1];
                        String statusVenda;
                        if (subtotalAtual >= 100.00) {
                            statusVenda = "VENDA ALTA";
                        } else {
                            statusVenda = "VENDA NORMAL";
                        }
                        System.out.printf("SUBTOTAL: R$ %.2f (%s)%n", subtotalAtual, statusVenda);
                    }
                }
            }

            if (qtd == 0) {
                System.out.println("SEM REGISTROS");
            } else {
                double total = calcularTotal(subtotais, qtd);
                double media = total / qtd;
                System.out.println("REGISTROS: " + qtd);
                System.out.printf("TOTAL: R$ %.2f%n", total);
                System.out.printf("MEDIA: R$ %.2f%n", media);
            }
        } catch (InputMismatchException e) {
            System.out.println("ENTRADA INVALIDA");
        } finally {
            input.close();
        }
    }
}


