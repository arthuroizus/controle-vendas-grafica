public class Cliente extends Pessoa{

    private int idCliente;

    public Cliente(String nome, String cpf, String telefone, String email, int idCliente){
        super(nome, cpf, telefone, email);
        this.idCliente = idCliente;
    }

    public int getIdCLiente() {
        return idCliente;
    }


}
