import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        try {
            int num = input.nextInt();
            for (int i = 0; i < num; i++) {
                int x = input.nextInt();

                boolean primo = true;

                for (int j = 2; j < x; j++) {

                    if (x % j == 0) {
                        primo = false;
                    }
                }
                if (primo) {
                    System.out.println(x + " eh primo");
                } else {
                    System.out.println(x + " nao eh primo");
                }
            }
        } catch( Exception e){
            System.out.println("ERRO!" + e.getMessage());
            }

        input.close();
    }
}
