package L1_Encapsulamento.Q1;

public class Aluno {
    private int matricula;
    private String nome;
    private double p1, p2, t1;

    public Aluno(int matricula, String nome, double p1, double p2, double t1){
        this.matricula = matricula;
        this.nome = nome;
        this.p1 = p1;
        this.p2 = p2;
        this.t1 = t1;
    }

    public int getMatricula() { 
        return matricula; 
    }
    
    public String getNome() { 
        return nome;
    }

    public double media(){
        return (p1*2.5 + p2*2.5 + t1*2)/7;
    }

    public double finalNecessaria(){
        if(media() >= 7 || media() < 5){
            return 0;
        }
        return 10-media();
    }



}
