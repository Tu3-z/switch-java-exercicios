import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String op = input.nextLine().toUpperCase();

        switch (op) {
            case "M":
                System.out.println("Bom dia");
                break;
            case "V":
                System.out.println("Boa tarde");
                break;
            case "N":
                System.out.println("Boa noite");
                break;
        }
        
        input.close();


    }
}
