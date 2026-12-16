import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        try {
            int A = input.nextInt();
            int B = input.nextInt();
            int PROD =0;

            PROD = A*B;

            System.out.println("PROD = " + PROD);

        } catch(InputMismatchException e){
            System.out.println("ERRO!" + e.getMessage());
        }

    input.close();
    }
}
