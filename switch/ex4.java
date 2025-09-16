import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Plano: ");
        String plano = input.nextLine().toUpperCase();

        System.out.print("Salário: ");
        double sal = input.nextDouble();

        switch (plano) {
            case "A":
                System.out.printf("Novo salário: R$%.1f", (sal + (sal * 0.10)));
                break;
            case "B":
                System.out.printf("Novo salário: R$%.1f", (sal + (sal * 0.15)));
                break;
            case "C":
                System.out.printf("Novo salário: R$%.1f", (sal + (sal * 0.20)));
                break;
        }
        
        input.close();

    }
}
