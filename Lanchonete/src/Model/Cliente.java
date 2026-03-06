package Model;

public class Cliente {
      private String Hamburguer;
      private String INgredientes;


      public Cliente(String Hamburguer, String Ingredientes) {
            this.Hamburguer = Hamburguer;
            this.Ingredientes = Ingredientes;
      }

      public void hello(){
      System.out.println("OLa mundo!");
      }
      public void Hello(){
            System.out.println("Ola mundo!");
      }
      public void  Bye(){
            System.out.println("Bye Bye Baby");
      }

      public String getNomeInteiro() {
            return Nome + " " + sobrenome;
      }

      public void setNome(String nome) {
            Nome = Nome;
      }

      public String getSobrenome() {
            return sobrenome;
      }

      public void setSobrenome(String sobrenome) {
            this.sobrenome = sobrenome;
      }
}
