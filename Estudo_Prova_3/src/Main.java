import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        int num;
        int contpositivo=0;

        do {
            num = input.nextInt();
            if(num > 0){
                contpositivo++;
            }
        }
        while (num != 0);

        System.out.printf("POSITIVO %d %n", contpositivo);

        input.close();
    }
}
