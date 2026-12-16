import java.util.Scanner;

public class Main {

    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Informe seu nome e em seguida a idade");
        String name1 = input.nextLine();
        int age1 = input.nextInt();
        input.nextLine();
        System.out.println("Informe seu nome e em seguida a idade");
        String name2 = input.nextLine();
        int age2 = input.nextInt();

        int dif = age1 - age2;

        System.out.println(Math.abs(dif));

    input.close();

    }
}
