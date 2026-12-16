import java.util.Scanner;
public class Main {

    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        int num = 0;

        System.out.println("Informe um numero");
        num = input.nextInt();

        if(num < 0){
            System.out.println("Numero invalido");
        } else {

            for (int i = 1; i <= 10; i++) {

                System.out.println(num * i);
            }
        }
        input.close();
    }
}
