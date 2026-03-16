import java.util.Scanner;

public class StudentMarksMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];   
        int choice;
        int total = 0;
        boolean entered = false;
            System.out.println("\n---- MENU ----");
            System.out.println("1. Enter Marks");
            System.out.println("2. Display Marks");
            System.out.println("3. Calculate Total");
            System.out.println("4. Calculate Average");
            System.out.println("5. Find Highest Mark");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            switch choice(){
                
            }