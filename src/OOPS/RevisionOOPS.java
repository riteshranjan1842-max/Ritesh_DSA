package OOPS;

public class RevisionOOPS {
    private static class Pokemon{
        int power;
        String type;

        Pokemon(String type, int power){ // setter
            this.type = type;
            this.power = power;
        }
    }
    static void main() {
          Pokemon p1 = new Pokemon("Electric", 80);


//          p1.name = "Pikachu";
//          p1.type = "Electric";
//          p1.power = 70;
//
//          Pokemon p2 = new Pokemon();
//          p2.name = "Charizard";
//          p2.type = "Fire";
//          p2.power = 110;
//          Pokemon p3 = p1; //p3 is shallow copy of p1(can control)
//         p3.type = "Water";
//        System.out.println(p1.type);
    }
}
