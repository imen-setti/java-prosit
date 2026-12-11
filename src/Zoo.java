public class Zoo {
    Animal[] t;
    private String name;
    String city;
    static final int nbrCages=15;
    int nbranimal;
    public Zoo(String name, String city) {
        t = new Animal[nbrCages];
        this.name = name;
        this.city = city;
    }

    public void displayZoo() {
        System.out.println(" the zoo name is " + name+"city is " + city +"nbrCages is \" + nbrCages");
    }

    int j;
    boolean addanimal(Animal a) {
        if (  (searchanimal(a)!= -1)) {
            System.out.println( "animal already  exists");

            return false;
        } else {
            t[nbranimal]=a;
            nbranimal++;
            System.out.println("Animal added successfully");
            return true;

        }
    }

    public void displayAllZoo() {
        System.out.println("  All the zoo: { name:" + name + ",city:" + city + ",nbrCages:" + nbrCages + " }");
        for (int i = 0; i < nbrCages; i++) {
            if (t[i] != null) {
                System.out.println("nombre de cages totale y compris vides : " + nbrCages);
                System.out.println("Animal N° "+i+": "+"{  "+t[i].name+" | "+t[i].family+" | "+t[i].age+"  }");

            } /*else {
                System.out.println("Case vide");}*/
        }
    }
    public int searchanimal(Animal a) {
        int i = 0;
        while (i < nbrCages) {
            if (t[i] != null && t[i].name.equals(a.name)) {
                System.out.println("Animal found :name =" + t[i].name +" index:" + i);
                return i;      // trouvé — on sort avec l'index
            } else {
                i++; }          // pas trouvé ICI, on essaie la case suivante
        }
        return -1;             // seulement après avoir tout vérifié, sans succès
    }



    boolean removeanimal(Animal a ) {

        if (searchanimal(a) != -1) {
            t[searchanimal(a)] = null;
            System.out.println("Animal removed ");
            return true;

        } else {
            return false;
        }
    }
       int sommecageplein(){
        int s=0;
        for (int i =0;i<nbrCages;i++){
            if(t[i]!=null) {
                s = s + 1;}
            }
        return s;
    }


    Zoo comparerzoo(Zoo z1,Zoo z2) {
        if (z1.sommecageplein() > z2.sommecageplein()) {
            System.out.println("z1 contient plus d'animeaux elle a:"+z1.sommecageplein());
            return z1;
        } else if (z1.sommecageplein() < z2.sommecageplein()) {
            System.out.println("z2 contient plus d'animeaux elle a:"+z2.sommecageplein());
            return z2;
        } else {
            System.out.println("les deux classe ont le meme nombre d'animeaux");
            return z1;
        }

    }


static boolean isZoofull(Zoo z){
        if (z.sommecageplein()<nbrCages){
            return false;}
        else return true;
        }
        static boolean isZooFull(Zoo zoo) {
        return zoo.j == zoo.nbrCages;  // "plein" = compteur a atteint la limite
    }



















































































































}
