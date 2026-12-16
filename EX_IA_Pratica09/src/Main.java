import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        int num = input.nextInt();
        int resultado = 0;

        for(int i = 0; i <= 10; i++){
            resultado = num*i;
            System.out.println(resultado);
        }


        input.close();
    }
}
