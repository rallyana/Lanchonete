import Model.Hamburguer;
import model.Cliente;
import model.Hamburguer;
import model.Pedido;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
       String nameLanche ="Lanchão da Ailão";

        double precoIngrediente = 25.00;
        System.out.println("Lanchão do Ailão");

        ArrayList<String> ingredienteList = new ArrayList<String>();
        ingredienteList.add("pao");
        ingredienteList.add("hamburguer");
        ingredienteList.add("queijo");
        ingredienteList.add("bacon");
        ingredienteList.add("jiló");
        ingredienteList.add("ovo");

       //ingredienteList.remove (4);
        //System.out.println(ingredienteList);
        System.out.println("Antes de tirar: = + Hamburguer.getIngredientes()");
        Hamburguer.tiraringrediente("jilo");
        System.out.println("Depois de tirar: " + Hamburguer.getIngrediente);

        ingredienteList.remove("jilo");
        System.out.println(ingredienteList);


        int cont_ing =0;
        for (int cont = 0 ; cont<6; cont++){
            cont_ing += 1;
            System.out.println(ingredienteList.get(cont));

        }
      System.out.println("Valor:R$ " + precoIngrediente);

    }
}


