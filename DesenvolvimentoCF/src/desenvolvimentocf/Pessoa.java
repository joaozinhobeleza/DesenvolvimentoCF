package desenvolvimentocf;

public class Pessoa {
    
    private String nome;
    private String sobreNome;
    private String telefone;
    private String cpf;
    private String rg;
    private int idade;
    private String email;
    private String cep;

    
    public Pessoa(String nome, String sobreNome, String telefone, String cpf, String rg, int idade, String email, String cep) {
        this.nome = nome;
        this.sobreNome = sobreNome;
        this.telefone = telefone;
        this.cpf = cpf;
        this.rg = rg;
        this.idade = idade;
        this.email = email;
        this.cep = cep;
    }

    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobreNome() {
        return sobreNome;
    }

    public void setSobreNome(String sobreNome) {
        this.sobreNome = sobreNome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    
    @Override
    public String toString() {
        return "Nome Completo: " + nome + " " + sobreNome + "\n" +
               "Idade: " + idade + "\n" +
               "CPF: " + cpf + "\n" +
               "RG: " + rg + "\n" +
               "Telefone: " + telefone + "\n" +
               "Email: " + email + "\n" +
               "CEP: " + cep;
    }
    
}
