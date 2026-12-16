import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int cod = input.nextInt();
        int qtd = input.nextInt();
        double preco = 0;
        boolean valido = true;

        switch (cod) {
            case 1:
                preco = 5.00 * qtd;
                break;

            case 2:
                preco = 8.50 * qtd;
                break;

            case 3:
                preco = 12.00 * qtd;
                break;

            default:
                valido = false;
        }
        if (valido) {
            System.out.printf("TOTAl = R$ %.2f %n", preco);
        } else {
            System.out.println("INVALIDO");
        }
            input.close();
        }
    }
