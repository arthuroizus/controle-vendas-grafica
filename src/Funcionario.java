public class Funcionario extends Pessoa {

private String idCracha;
private String cargo;

public Funcionario(String nome, String cpf, String telefone, String email, String idCracha, String cargo){
    super(nome, cpf, telefone, email);
    this.idCracha = idCracha;
    this.cargo = cargo;
}

public String getIdCracha() {
    return idCracha;
}
public void setIdCracha(String idCracha) {
    this.idCracha = idCracha;
}
public String getCargo() {
    return cargo;
}
public void setCargo(String cargo) {
    this.cargo = cargo;
}




}
