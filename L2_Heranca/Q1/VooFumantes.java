package L2_Heranca.Q1;

public class VooFumantes extends Voo {

    private boolean[] ocupadas;
    private int cadeirasFumantes;

    public VooFumantes(int numero, Data data, int maxVagas, int cadeirasFumantes) {
        super(numero, data);
        this.ocupadas = new boolean[maxVagas];
        this.cadeirasFumantes = cadeirasFumantes;
    }

    public int maxVagas() {
        return ocupadas.length;
    }

    public int cadeirasFumantes() {
        return cadeirasFumantes;
    }

    public char tipo(int cadeira) {
        if (cadeira > ocupadas.length - cadeirasFumantes) {
            return 'F';
        }
        return 'N';
    }

    @Override
    public int proximoLivre() {
        for (int i = 0; i < ocupadas.length; i++) {
            if (!ocupadas[i]) {
                return i + 1;
            }
        }
        return 0;
    }

    @Override
    public boolean verifica(int cadeira) {
        if (cadeira < 1 || cadeira > ocupadas.length) {
            return false;
        }
        return ocupadas[cadeira - 1];
    }

    @Override
    public boolean ocupa(int cadeira) {
        if (cadeira < 1 || cadeira > ocupadas.length || ocupadas[cadeira - 1]) {
            return false;
        }
        ocupadas[cadeira - 1] = true;
        return true;
    }

    @Override
    public int vagas() {
        int livres = 0;
        for (boolean o : ocupadas) {
            if (!o) {
                livres++;
            }
        }
        return livres;
    }
}