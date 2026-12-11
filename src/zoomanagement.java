import java.util.Scanner;

public class zoomanagement {
    public static void main(String[] args) {

        //Scanner scanner = new Scanner(System.in); System.out.print("Enter the cages number and zoo name: ");
       // int nbrCages = scanner.nextInt();scanner.nextLine(); /* vider le buffer*/String zooName = scanner.nextLine();System.out.println(zooName + " has " + nbrCages + " cages.");


        // objet de la classes animal
        Animal lion = new Animal("Cats","lion",4,false);
        Animal lion2 = new Animal("Cats","lion",4,false);

        Animal panda = new Animal("bear","panda",4,true);
        Animal tiger = new Animal("Tigers","tiger",4,true);
        Animal moustique = new Animal("moustiques","moustique",4,true);

        // la classe Zoo remplir le tableau par des animeaux de l'objet z1
        Zoo z1 =new Zoo("Belvedere","Tunis",10);
        z1.addanimal(lion);
        z1.addanimal(panda);
       // z1.addanimal(elephant);
        z1.addanimal(moustique);

        //Affichage
        //System.out.println(" animal name is "+ tiger.toString());
        //lion.displayAnimal();
        z1.displayZoo();

        z1 .displayAllZoo();
        z1.searchanimal(lion2);
        z1.removeanimal(lion);
        System.out.println("*************************");
        z1 .displayAllZoo();
    }

































































































}