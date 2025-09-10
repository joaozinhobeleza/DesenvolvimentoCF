package desenvolvimentocf;

public class Aluno extends Pessoa {
    
    private String matricula;
    private String curso;
    private String responsavel; 

    
    public Aluno(String nome, String sobreNome, String telefone, String cpf, String rg, int idade, String email, String cep, String matricula, String curso, String responsavel) {
        
        super(nome, sobreNome, telefone, cpf, rg, idade, email, cep);
        this.matricula = matricula;
        this.curso = curso;
        this.responsavel = responsavel;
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

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    
    @Override
    public String toString() {
        
        return super.toString() + "\n" +
               "Matrícula: " + matricula + "\n" +
               "Curso: " + curso + "\n" +
               "Responsável: " + responsavel;
    }
    
}
