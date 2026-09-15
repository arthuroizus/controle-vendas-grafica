
public class ItemDoEstoque {

     private int quantidade;
       private ItemEstocavel item;


          public ItemDoEstoque(ItemEstocavel item, int quantidade){
        this.item = item;
        this.quantidade = quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

     public ItemEstocavel getItem() {
         return item;
     }

}
