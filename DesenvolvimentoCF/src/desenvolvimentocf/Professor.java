package desenvolvimentocf;

public class Professor extends Pessoa {
    
    private String matricula;
    private String curso;

    
    public Professor(String nome, String sobreNome, String telefone, String cpf, String rg, int idade, String email, String cep, String matricula, String curso) {
        
        super(nome, sobreNome, telefone, cpf, rg, idade, email, cep);
        this.matricula = matricula;
        this.curso = curso;
    }

    
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    
    @Override
    public String toString() {
        
        return super.toString() + "\n" +
               "Matrícula: " + matricula + "\n" +
               "Curso que leciona: " + curso;
    }
    
}
