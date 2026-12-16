import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int n1 = input.nextInt();
        int n2 = input.nextInt();
        int n3 = input.nextInt();

        if(n1> n2 && n1 >n3){
            System.out.println(n1 + " é o maior número");
        } else if(n2 > n1 && n2>n3){
            System.out.println(n2 + " é o maior número");
        } else {
            System.out.println(n3 + " é o maior número");
        }

        input.close();
    }
}
