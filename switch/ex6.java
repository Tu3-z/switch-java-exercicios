import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Cod: ");
        int cod = input.nextInt();
        System.out.print("Quantidade: ");
        int qnt = input.nextInt();
        double price;

        switch (cod) {
            case 100:
                System.out.println("Cachorro Quente");
                price = 1.20 * qnt;
                System.out.printf("Valor a ser pago: R$%.2f", price);
                break;
            case 101:
                System.out.println("Bauru Simples");
                price = 1.30 * qnt;
                System.out.printf("Valor a ser pago: R$%.2f", price);
                break;
            case 102:
                System.out.println("Bauru com Ovo");
                price = 1.50 * qnt;
                System.out.printf("Valor a ser pago: R$%.2f", price);
                break;
            case 103:
                System.out.println("Hamburguer");
                price = 1.20 * qnt;
                System.out.printf("Valor a ser pago: R$%.2f", price);
                break;
            case 104:
                System.out.println("Cheeseburguer");
                price = 1.30 * qnt;
                System.out.printf("Valor a ser pago: R$%.2f", price);
                break;
            case 105:
                System.out.println("Refrigerante");
                price = 1.00 * qnt;
                System.out.printf("Valor a ser pago: R$%.2f", price);
                break;

        }

        input.close();

    }
}
