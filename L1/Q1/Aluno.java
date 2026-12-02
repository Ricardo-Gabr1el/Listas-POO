package L1.Q1;

public class Aluno {
    private static double peso_prova = 2.5;
    private static double peso_trabalho=2.0;
    private static double peso_total=(peso_prova*2)+peso_trabalho;
    private String nome;
    private int matricula;
    private double nota1, nota2, nota_trabalho;

    public Aluno(String nome, int matricula, double nota1, double nota2, double nota_trabalho){
        this.nome=nome; 
        this.matricula=matricula; 
        this.nota1=nota1; 
        this.nota2=nota2; 
        this.nota_trabalho=nota_trabalho;
    }

    public double media(){
        return (nota1*peso_prova+nota2*peso_prova+nota_trabalho*peso_trabalho)/peso_total;
    }

    public double finalNecessaria(){
        if(media()>4.0 && media()<7.0){
            return 14-media();
        } else {
            return 0;
        }
    }
}
