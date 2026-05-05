package geovane_quinhone.demo.model;


public class GeovaneAluno {

    private Long ra;
    private String nome;
    private String cpf;
    private Integer idade;
    private String endereco;

    public GeovaneAluno(){}

    public GeovaneAluno(Long ra, String nome, String cpf, Integer idade, String endereco) {
        this.ra = ra;
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.endereco = endereco;
    }

    public Long getRa() {return ra;}
    public void setRa(Long ra) {this.ra = ra;}

    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}

    public String getCpf() {return cpf;}
    public void setCpf(String cpf) {this.cpf = cpf;}

    public Integer getIdade() {return idade;}
    public void setIdade(Integer idade) {this.idade = idade;}

    public String getEndereco() {return endereco;}
    public void setEndereco(String endereco) {this.endereco = endereco;}

    @Override
    public String toString() {
        return "GeovaneAluno{" +
                "ra=" + ra +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", idade='" + idade + '\'' +
                ", endereco='" + endereco + '\'' +
                '}';
    }
}
