import java.util.Scanner;
public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        double peso = 0;
        double altura = 0;
        double imc = 0;

        System.out.println("Informe seu peso :");
        peso = input.nextDouble();

        System.out.println("Informe altura :");
        altura = input.nextDouble();

        imc = peso/(Math.pow(altura, 2));

        if(imc <= 18.5){
            System.out.println("Abaixo do peso");
        } else if (imc<= 24.9){
            System.out.println("peso ideal");
        } else if (imc <=29.9) {
            System.out.println("Levemente acima do peso");
        } else if (imc <=34.9) {
        System.out.println("Obesidade grau I");
        } else if (imc <=39.9) {
        System.out.println("Obesidade grau II");
        } else {
        System.out.println("Obesidade grau III");
        }

        input.close();
    }
}
