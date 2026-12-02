package L1_Encapsulamento.Q1;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno(2026110624, "Ítalo", 10, 5, 0);

        System.out.printf("Media: %.2f\n", a1.media());
        if(a1.finalNecessaria() == 0){
           System.out.println("Não vai pra final"); 
        } else{
             System.out.printf("Final necessaria: %.2f\n", a1.finalNecessaria());
        }
    }
}
