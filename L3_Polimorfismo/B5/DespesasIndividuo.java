package L3_Polimorfismo.B5;

public class DespesasIndividuo {
    private DespesaMes[] despesas;
    private String CPF;

    public DespesasIndividuo(String CPF, DespesaMes[] despesas ){
        this.CPF = CPF;
        this.despesas = despesas;
    }

    public String getCPF(){
        return CPF;
    }

    public DespesaMes totalizaMes(int mes){
        float soma = 0;
        for(int i = 0; i < despesas.length; i++){
            if(despesas[i] != null && despesas[i].getMes() == mes){
                soma += despesas[i].getValor();
            }
        }
        return new DespesaMes(mes, soma);
    }


}
