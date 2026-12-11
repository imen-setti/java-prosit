public class Main {
    public static void main(String[] args) {

        //Scanner scanner = new Scanner(System.in); System.out.print("Enter the cages number and zoo name: ");
        // int nbrCages = scanner.nextInt();scanner.nextLine(); /* vider le buffer*/String zooName = scanner.nextLine();System.out.println(zooName + " has " + nbrCages + " cages.");


        // objet de la classes animal
        Animal lion = new Animal("Cats", "lion", 4, false);
        Animal lion2 = new Animal("Cats", "lion", 4, false);
        Animal panda = new Animal("bear", "panda", 4, true);
        Animal tiger = new Animal("Tigers", "tiger", 4, true);
        Animal moustique = new Animal("moustiques", "moustique", 4, true);
        Animal elephant = new Animal("elephants", "elephant", 10, true);


        // la classe Zoo remplir le tableau par des animeaux de l'objet z1
        Zoo z1 = new Zoo("Belvedere", "Tunis");
        Zoo z2 = new Zoo("Belvedere", "Tunis");

        z1.addanimal(lion);
        z2.addanimal(panda);


        System.out.println("------------------ALL ZOO--------------------------------");
        z1.displayAllZoo();

        System.out.println("----------------- SEARCH ANIMAL---------------------------------");
        z1.searchanimal(lion2);
        System.out.println("--------------------------------------------------");

        System.out.println("------------------- REMOVE ANIMAL-------------------------------");
        z1.removeanimal(lion);
        System.out.println("--------------------------------------------------");


        z1.comparerzoo(z1, z2);
        System.out.println("z1:" + z1.sommecageplein());
        System.out.println("z2:" + z2.sommecageplein());
        Zoo.isZoofull(z1);


    }}