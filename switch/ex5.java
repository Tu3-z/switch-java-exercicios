import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int x, y;

        x = input.nextInt();
        y = input.nextInt();
        input.nextLine();

        String o = input.nextLine().toUpperCase();

        switch (o) {
            case "M":
                media(x, y);
                break;
            case "S":
                dif(x, y);
                break;
            case "P":
                produto(x, y);
                break;
            case "D":
                divisao(x, y);
                break;
        }
        
        input.close();


    }

    public static void media(int x, int y) {
        System.out.println((x + y) / 2);
    }

    public static void dif(int x, int y) {
        int r = x - y;
        if (r < 0) {
            System.out.println(r*(-1));
        }

        else {
            System.out.println(r);
        }
    }

    public static void produto(int x, int y) {
        System.out.println(x * y);
    }

    public static void divisao(int x, int y) {
        System.out.println(x / y);
    }


}
