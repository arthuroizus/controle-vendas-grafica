public class Material extends ItemEstocavel {

    private double precoCompra;

    public Material(int idItem, String nomeItem , double precoCompra) {
        super(idItem, nomeItem);
        this.precoCompra = precoCompra;
    }

    public double getPrecoCompra(){
        return precoCompra;
    }

}
