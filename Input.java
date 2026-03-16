import java.util.Scanner;

public class Input{
    public static void main(String[] args) {

        System.out.print("Enter two numbers: ");
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println("Before swapping: x = " + x + ", y = " + y);

        int temp = x;
        x = y;
        y = temp;

        System.out.println("After swapping: x = " + x + ", y = " + y);

        sc.close();   // ✅ correct location
    }
}