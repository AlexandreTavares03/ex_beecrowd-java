import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int n1 = input.nextInt();
        int n2 = input.nextInt();

        int soma = n1 + n2;
        int diferenca = (Math.abs(n1 - n2));
        int prod = n1 * n2;
        int divInt = n1 / n2;
        double divReal = n1 / n2;

        System.out.println(soma);
        System.out.println(diferenca);
        System.out.println(prod);
        System.out.println(divInt);
        System.out.println(divReal);

        input.close();
    }
}
