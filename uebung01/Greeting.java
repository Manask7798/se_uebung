package uebung01;
import java.util.Scanner;

public class Greeting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Wie heißt du?");
        String name = input.nextLine();
        System.out.println("Hallo, " + name + "!");

        input.close();
    }
}
