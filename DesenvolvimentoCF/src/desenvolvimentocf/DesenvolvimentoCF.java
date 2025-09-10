package desenvolvimentocf;

public class DesenvolvimentoCF {

    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println("--- Formulário de Cadastro ---");

        
        System.out.println("\n------------------------------");
        System.out.println("CADASTRO GERAL (PESSOA)");
        System.out.println("------------------------------");
        Pessoa pessoa = new Pessoa(
            "Lucas", "Crippa", "51988776655", "123.456.789-00", 
            "1234567890", 45, "Lucascrippa@email.com", "93210-123"
        );
        System.out.println(pessoa.toString());

        
        System.out.println("\n------------------------------");
        System.out.println("CADASTRO DE PROFESSOR");
        System.out.println("------------------------------");
        Professor professor = new Professor(
            "Nathan", "Benedetto", "51999887766", "098.765.432-11", 
            "0987654321", 38, "nathanbenne@email.com", "93220-456",
            "PROF-00123", "Ciência da Computação"
        );
        System.out.println(professor.toString());
        
       
        System.out.println("\n------------------------------");
        System.out.println("CADASTRO DE ALUNO");
        System.out.println("------------------------------");
        Aluno aluno = new Aluno(
            "João", "Porto", "51911223344", "111.222.333-44",
            "1122334455", 19, "jvporto@email.com", "93230-789",
            "ALUNO-00456", "Engenharia de Software", "Lucas Crippa"
        );
        System.out.println(aluno.toString());
        System.out.println("\n------------------------------");
        
    }
    
}
