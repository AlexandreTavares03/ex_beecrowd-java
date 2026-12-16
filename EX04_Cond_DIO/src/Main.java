import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Informe o primeiro numero");
        int num1 = input.nextInt();
        int numN = 0;
        int resto = 0;

        while (true) {
            System.out.println("Informe outros numeros");
            numN = input.nextInt();

            if (numN < num1) {
                System.out.println("ATENÇÃO!! O segundo numero digitado deve ver maior q o primeiro");
                continue;
            }

            resto = numN % num1;
            System.out.println("Resto " + resto);

            if (resto != 0) {
                break;
            }

        }
        input.close();
    }
}

