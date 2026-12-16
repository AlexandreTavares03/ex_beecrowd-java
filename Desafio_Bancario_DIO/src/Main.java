import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String operacao = scanner.nextLine();

        if (!operacao.equals(operacao.toUpperCase())) {
            System.out.println("INVALID");
        } else {
            switch(operacao){
                case "DEPOSITO" :
                    System.out.println("VALID");
                    break;

                case "SAQUE":
                    System.out.println("VALID");
                    break;

                case "TRANSFERENCIA":
                    System.out.println("VALID");
                    break;

                default:
                    System.out.println("INVALID");
                    break;
            }
        }

        scanner.close();
    }
}