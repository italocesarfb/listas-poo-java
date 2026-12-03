package L1_Encapsulamento.Q4;

public class Main {
    public static void main(String[] args) {
        Gabarito gabarito = new Gabarito();

        // Gabarito esperado: A, B, C, D, B | A, B, E, A, E | A, E, C, C, A
        Prova p1 = new Prova(gabarito);
        Prova p2 = new Prova(gabarito);

        // Aluno 1: acerta as 5 PRIMEIRAS (valem 0.5 cada = 2.5 pontos) e erra o resto
        char[] respAluno1 = {'A', 'B', 'C', 'D', 'B', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X'};
        
        // Aluno 2: erra as 10 primeiras e acerta as 5 ÚLTIMAS (valem 1.0 cada = 5.0 pontos)
        char[] respAluno2 = {'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'A', 'E', 'C', 'C', 'A'};

        // Preenche as respostas sequencialmente usando respostaAluno()
        for (int i = 0; i < 15; i++) {
            p1.respostaAluno(respAluno1[i]);
            p2.respostaAluno(respAluno2[i]);
        }

        System.out.println("=== Aluno 1 ===");
        System.out.println("Acertos: " + p1.acertos());
        System.out.println("Nota: " + p1.nota());

        System.out.println("\n=== Aluno 2 ===");
        System.out.println("Acertos: " + p2.acertos());
        System.out.println("Nota: " + p2.nota());

        // Os dois tiveram 5 acertos, mas o desempate deve retornar 5.0 (nota do Aluno 2)
        System.out.println("\nMaior nota (critério da questão): " + p1.maior(p2));
    }
}