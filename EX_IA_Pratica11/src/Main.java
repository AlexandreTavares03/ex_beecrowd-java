import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int nota = 0;
        do{
        nota = input.nextInt();
            if(nota<0 || nota >10){
                 System.out.println("Nota invalida! Digite novamente");
            }
        } while (nota<0 || nota > 10);



        System.out.println("Nota valida registrada: " +nota);

        input.close();
    }
}
