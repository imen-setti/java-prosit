public class Zoo {
    Animal[] t;
    String name;
    String city;
    int nbrCages;

    public Zoo(String name, String city, int nbrCages) {
        t = new Animal[nbrCages];
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;

    }

    public void displayZoo() {
        System.out.println(" the zoo name is " + name);
        System.out.println(" the zoo city is " + city);
        System.out.println(" the zoo nbrCages is " + nbrCages);


    }

    int j;

    boolean addanimal(Animal a) {
        if (j < nbrCages && (searchanimal(a)== -1)) {
            t[j] = a;
            j++;
            return true;
        } else {
            return false;
        }
    }

    public void displayAllZoo() {
        System.out.println(" the zoo: \n name:" + name + "\n city:" + city + "\n nbrCages:" + nbrCages);
        for (int i = 0; i < nbrCages; i++) {
            if (t[i] != null) {
                System.out.println("animal name = " + t[i].name);
                System.out.println(t[i]);

            } else {
                System.out.println("Case vide");}
        }
    }
    public int searchanimal(Animal a) {
        int i = 0;
        while (i < nbrCages) {
            if (t[i] != null && t[i].name.equals(a.name)) {
                System.out.println("Animal found :\n name =" + t[i].name + "\n index:" + i);
                return i;      // trouvé — on sort avec l'index
            } else {
                i++; }          // pas trouvé ICI, on essaie la case suivante
        }
        return -1;             // seulement après avoir tout vérifié, sans succès
    }



    boolean removeanimal(Animal a ) {

        if (searchanimal(a)!= -1){
            t[searchanimal(a)] = null;
            System.out.println("Animal removed ");
            return true;

        }
            else { return false ;}
        }



































































}
