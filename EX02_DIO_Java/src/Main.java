import java.util.Scanner;

public class Main {

    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        int num = input.nextInt();

        int area = num*num;

        System.out.println(area);

        input.close();
    }
}
