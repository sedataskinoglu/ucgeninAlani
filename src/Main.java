import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int a,b,c;

        Scanner input = new Scanner(System.in);

        System.out.print("1. kenari giriniz:");
        a=input.nextInt();

        System.out.print("2. kenari giriniz:");
        b=input.nextInt();

        System.out.print("3. kenari giriniz:");
        c=input.nextInt();

        double u=(a+b+c) / 2;
        double alan=Math.sqrt(u* (u-a) * (u-b) * (u-c));

        System.out.println("Ucgenin alani:" + alan);

    }
}