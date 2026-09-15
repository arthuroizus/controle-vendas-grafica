import java.util.ArrayList;
import java.util.List;

public class Estoque {

     private static Estoque instancia;

      public static Estoque getInstancia(){
            if(instancia == null){
                instancia = new Estoque();
            }
            return instancia;
        }

    List<ItemDoEstoque> itemDoEstoques;


     private Estoque(){
        
            this.itemDoEstoques = new ArrayList<>();

     }
    

}
