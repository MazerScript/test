import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

    
        System.out.println("Enter your name:");
        String name = scanner.nextLine();

        System.out.println("Enter your age:");
        int age = scanner.nextInt();

        System.out.println("You are a student (true/false):");
        boolean isStudent = scanner.nextBoolean();
        double gpa = 0;

    if (isStudent){
        System.out.println("Enter your gpa: ");
        gpa = scanner.nextDouble();
    }
        System.out.println("Nice to meet you, " + name + ".");
        System.out.println("You are " + age + " years old.");
    if (isStudent){
        System.out.println("Your gpa is: " + gpa);
    }

        scanner.close();
    }
}