package OOPS;

class Pokemon{
    int power;
    String type;
    Pokemon(){}
    Pokemon(String type, int power){
        this.power = power;
        this.type = type;
    }
    void print(){
        System.out.println(this.power+" "+this.type);
    }
}
class StrongPokemon extends Pokemon{ // child class
    String ability;
}
class LegendryPokemon extends Pokemon{ // child class
    String ability;
}
class GodPokemon extends LegendryPokemon{ // Grandchild class
    char tag;
}
public class Inheritence {
    static void main() {
          LegendryPokemon l = new LegendryPokemon();

    }
}
