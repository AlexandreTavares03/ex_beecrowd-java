import java.util.Scanner;

public class Main {

    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        System.out.println("Digite a base");
        double base = input.nextDouble();

        System.out.println("Digite a altura");
        double altura = input.nextDouble();

        double area = base*altura;

        System.out.println(area);

        input.close();
    }
}
