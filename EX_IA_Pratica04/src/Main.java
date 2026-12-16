import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a distancia em KM");
        double distKM = input.nextDouble();

        double distMetros = distKM * 1000;
        double distCent = distKM * 100000;

        System.out.printf("A distancia em metros é : %,.2f%n", distMetros);
        System.out.printf("A distancia em centimetros é : %,.2f%n", distCent);

        input.close();
    }
}
