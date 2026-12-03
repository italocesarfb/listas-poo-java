package L1_Encapsulamento.Q4;

public class Gabarito {
    private char[] respostas = {'A', 'B', 'C', 'D', 'B', 
                                'A', 'B', 'E', 'A', 'E', 'A', 
                                'E', 'C', 'C', 'A'};

    public char respostaQuestao(int numeroQuestao){
        return respostas[numeroQuestao-1];
    }
}
