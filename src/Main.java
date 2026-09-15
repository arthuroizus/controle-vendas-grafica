
public class Main {
    public static void main(String[] args) {

        Cliente novoCliente = new Cliente("Marcos", "19802838392" , "84996030252" , "marcosjunior3498@gmail.com", 1011);

        Sistema sistema = Sistema.getInstancia();

        sistema.adicionarCliente(novoCliente);

        sistema.getClientes();
        System.out.println("o cliente: " + novoCliente.getNome() + " foi adicionado ao sistema");
    }
}