public class Funcionario {
    private int Id;
    private String Nome;
    private double Salario;

    public Funcionario(int id, String nome, double salario) {
        Id = id;
        Nome = nome;
        Salario = salario;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double salario) {
        Salario = salario;
    }

    @Override
    public String toString() {
        return "ID: " + Id + ", Nome: " + Nome + ", Salário: " + Salario;
    }


    public void aumentarSalario(double porcentagem) {
        Salario = Salario + Salario * porcentagem / 100;
    }

}
