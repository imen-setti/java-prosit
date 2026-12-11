import java.util.Scanner;

public class zoomanagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the cages number: ");
        int nbrCages = scanner.nextInt();
        scanner.nextLine(); // vider le buffer
        System.out.print("Enter your zoo name: ");
        String zooName = scanner.nextLine();
        System.out.println(zooName + " has " + nbrCages + " cages.");


    }
}