import java.util.Date;
import java.util.List;

public class OrdemCompra {


    private double valorTotalCompra;
    private List<String> itemOrdemCompra;
    private Date dataPedido;
    private int idOrdemCompra;

    public int getIdOrdemCompra() {
        return idOrdemCompra;
    }

    public void setIdOrdemCompra(int idOrdemCompra) {
        this.idOrdemCompra = idOrdemCompra;
    }



    public Date getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(Date dataPedido) {
        this.dataPedido = dataPedido;
    }



    public List<String> getItemOrdemCompra() {
        return itemOrdemCompra;
    }

    public void setItemOrdemCompra(List<String> itemOrdemCompra) {
        this.itemOrdemCompra = itemOrdemCompra;
    }



    public double getValorTotalCompra() {
        return valorTotalCompra;
    }

    public void setValorTotalCompra(double valorTotalCompra) {
        this.valorTotalCompra = valorTotalCompra;
    }
}
