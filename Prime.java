import java.util.Scanner;
public class Prime{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();
        if(isPrime(num)){
            System.out.println(num+" is a Prime Number");
        }
        else{
            System.out.println(num+" is not a Prime Number");
        }
    }
    public static boolean isprimex(int num){
        if(num <=1){
            return false;
        }
        if(num == 2){
            return true;
        }
        double x = Math.sqrt(num);
        for(int i=2;i<=x;i++){
            if(num%i == 0){
                return false;
            }
            return true;
        }
    }
}