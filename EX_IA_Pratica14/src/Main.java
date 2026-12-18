import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int N = input.nextInt();

        for(int i = 0; i <= 10; i++){
            System.out.println(N+i);
        }

        input.close();
    }
}
