import java.util.Scanner;

public class main {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        int x = input.nextInt();

        if(x % 2 == 0 && x >= 10 && x <= 50){
            System.out.println("VALIDO");
        } else {
            System.out.println("INVALIDO");
        }

       input.close();
    }
}
