import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("mid: ");
        double mid = sc.nextDouble();
        if (mid <= 25) {
            System.out.println("fail");
            sc.close();
            return;
        }

        System.out.print("end: ");
        double end = sc.nextDouble();
        if (end <= 25) {
            System.out.println("fail");
            sc.close();
            return;
        }

        System.out.print("final: ");
        double fin = sc.nextDouble();

        double total = mid * 0.3 + end * 0.3 + fin * 0.4;

        System.out.println("total: " + total);
        System.out.println(total >= 50 ? "pass" : "fail");

        sc.close();
    }
}
