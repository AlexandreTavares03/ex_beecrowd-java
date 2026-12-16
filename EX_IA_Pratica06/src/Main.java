import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite 3 notas");
        double n1=0, n2=0, n3=0;
        n1 = input.nextDouble();
        n2 = input.nextDouble();
        n3 = input.nextDouble();

        double media = (n1+n2+n3)/3;
        System.out.printf("A media e: %.2f%n", media);

        if(media >= 7.0){
            System.out.println("APROVADO");
        } else if (media >=5.0 && media <=6.9){
            System.out.println("EXAME");
        } else {
            System.out.println("REPROVADO");
        }

        input.close();
    }
}
