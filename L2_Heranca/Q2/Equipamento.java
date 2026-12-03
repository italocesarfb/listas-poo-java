package L2_Heranca.Q2;

public class Equipamento {
    private int[] valor;

    public Equipamento(int numeroEquipamentos){
        valor = new int[numeroEquipamentos];
    }

    public int getNumeroEquipamentos(){
        return  this.valor.length;
    }

    public int getValor(int numeroEquipamento){
        return this.valor[numeroEquipamento];
    }

    public void setValor(int numeroEquipamento, int valorEquipamento){
        valor[numeroEquipamento] = valorEquipamento;
    }
}
