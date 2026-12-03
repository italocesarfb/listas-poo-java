package L2_Heranca.Q2;

public class EquipamentoCorrigido extends Equipamento {
    private int mesCorrente;
    private int[] mesCompra;

    public EquipamentoCorrigido(int numeroEquipamentos, int mesCorrente){
        super(numeroEquipamentos);
        mesCompra = new int[numeroEquipamentos];
        this.mesCorrente = mesCorrente;
    }

    public int getMesCompra(int numeroEquipamentos){
        return mesCompra[numeroEquipamentos];
    }

    public void setMesCompra(int numeroEquipamentos, int mesCompra){
        this.mesCompra[numeroEquipamentos] = mesCompra;
    }
    
    public void corrige(int percentual){
        for(int i = 0; i < getNumeroEquipamentos(); i++){
           if(mesCompra[i] == mesCorrente){
                int valorAtual = getValor(i);
                setValor(i, valorAtual + (valorAtual * percentual/100));
           }
        }
        mesCorrente++;
        if(mesCorrente > 12){
            mesCorrente = 1;
        }
    }

    public void substitui(EquipamentoCorrigido Equi){
        if(getNumeroEquipamentos() == Equi.getNumeroEquipamentos()){
            for(int i = 0; i < getNumeroEquipamentos(); i++){
                mesCompra[i] = Equi.getMesCompra(i);
                setValor(i, Equi.getValor(i));
            }
        }
    }
}
