package L1_Encapsulamento.Q4;

public class Prova {
    private Gabarito respostaGabarito;
    private char[] respostas = new char[15];
    private int numero = 0;


    public Prova(Gabarito respostaGabarito){
        this.respostaGabarito = respostaGabarito;
    }

    public void respostaAluno(char respostaDada){
        if(numero >= 15){
            return;
        }
        respostas[numero] = Character.toUpperCase(respostaDada);
        numero++;
    }

    public int acertos(){
        int acertados = 0;
        for(int i = 0; i < numero; i++){
            if(respostas[i] == respostaGabarito.respostaQuestao(i + 1)){
                acertados++;
            }
        }
        return acertados;
    }

    public double nota(){
        double notaTotal = 0;
        for(int i = 0; i < numero; i++){
            if(respostas[i] == respostaGabarito.respostaQuestao(i + 1)){
                if( i < 10){
                    notaTotal += 0.5;
                } else{
                    notaTotal += 1;
                }
            }
        }
        return notaTotal;
    }

    public double maior(Prova outraProva) {
    // Salva os resultados em variáveis locais para não rodar os loops várias vezes nos ifs
        int meusAcertos = this.acertos();
        int outrosAcertos = outraProva.acertos();
        double minhaNota = this.nota();
        double outraNota = outraProva.nota();

        // 1º critério: quem acertou mais questões
        if (meusAcertos > outrosAcertos) {
            return minhaNota;
        } else if (outrosAcertos > meusAcertos) {
            return outraNota;
        }

        // 2º critério (se empatou nos acertos): quem tirou a maior nota (ou minhaNota se empatar de novo)
        if (minhaNota >= outraNota) {
            return minhaNota;
        } else {
            return outraNota;
        }
    }
}