import java.util.ArrayList;
import java.util.List;

public class Sistema {

         private static Sistema instancia;

         public static Sistema getInstancia(){
            if(instancia == null){
                instancia = new Sistema();
            }
            return instancia;
        }

     List<Cliente> Cliente ;
     List<PedidoServico> PedidoServico ;
     List<Funcionario> Funcionarios ;
     List<OrdemCompra> OrdemCompra ;
     List<ItemDoEstoque> itemDoEstoques;

        private Sistema() {

        this.Cliente = new ArrayList<>();
        this.PedidoServico = new ArrayList<>();
        this.Funcionarios = new ArrayList<>();
        this.OrdemCompra = new ArrayList<>();
        this.itemDoEstoques = new ArrayList<>();
    }

    //funcoes

    public void adicionarCliente(Cliente novoCliente){
        this.Cliente.add(novoCliente);
    }

    public List<Cliente> getClientes(){
        return Cliente;
    }
    public void adicionarFuncionario(Funcionario novoFuncionario){
            this.Funcionarios.add(novoFuncionario);
    }
    public void novoPedido (PedidoServico novoPedido){
            this.PedidoServico.add(novoPedido);
    }
    public void novaCompra(OrdemCompra novaCompra){
            this.OrdemCompra.add(novaCompra);
    }
    public void novoItemEstoque(ItemDoEstoque novoItemEstoque){
            this.itemDoEstoques.add(novoItemEstoque);
    }

    public void removerPorId(int idParaRemover) {
        // Tradução: "Remova da lista SE o id do item for igual ao idParaRemover"
        this.itemDoEstoques.removeIf(item -> item.getIdItem() == idParaRemover);


    }


}
