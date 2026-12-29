import java.util.Scanner;

class Input {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = inp.nextLine();

        System.out.print("Enter your age: ");
        int age = inp.nextInt();

        System.out.println("Hello, " + name + "! You are " + age + " years old.");

        inp.close();
    }
}