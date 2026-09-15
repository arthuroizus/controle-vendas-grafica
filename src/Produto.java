public class Produto extends ItemEstocavel {

    private double preco;

    public Produto (int idIte, String nomeItem, double preco){
        super(idIte, nomeItem);
        this.preco = preco;
    }

     public double getPreco() {
        return preco;
    }
    
}
