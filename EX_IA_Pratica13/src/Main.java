import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int qtdMacas= input.nextInt();
        double custo = 0;

        if(qtdMacas>=12){
            custo= qtdMacas * 1.30;
            System.out.printf("%d maças = %.2f%n", qtdMacas, custo);

        } else {
            custo= qtdMacas * 1.80;
            System.out.printf("%d maças = %.2f%n", qtdMacas, custo);
        }
        input.close();
    }
}
