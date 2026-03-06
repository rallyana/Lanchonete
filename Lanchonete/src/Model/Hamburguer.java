package Model;

public class Hamburguer {
    public String Ingrediente;
    public String Ingrediente2;
    public String Ingrediente3;
    public String Ingrediente4;

    public Hamburguer(String Ingrediente,String Ingrediente2,String Ingrediente3,String Ingrediente4) {
            this.Ingrediente = Ingrediente;
            this.Ingrediente2 = Ingrediente2;
            this.Ingrediente3 = Ingrediente3;
            this.Ingrediente4 = Ingrediente4;
    }
    public String getHamburgao(){
        return Ingrediente + " " + ingrediente2 + " " + ingrediente3 + " " + ingrediente4;
    }
}
