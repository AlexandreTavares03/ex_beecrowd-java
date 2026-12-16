import java.util.Scanner;

public class Main {

    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

       System.out.println("Informe seu primeiro nome");
       String name = input.nextLine();

       System.out.println("Informe o ano do seu nascimento");
       int date = input.nextInt();

       int age = 2026 - date;

       System.out.printf("Ola %s você tem %d anos", name, age);

       input.close();
    }
}
