package L1_Encapsulamento.Q3;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano){
        if(dataValida(dia, mes, ano)){
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        }else{
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }
    }

    private boolean dataValida(int dia, int mes, int ano){
        if(ano < 1 || mes < 1 || mes > 12 || dia < 1){
            return false;
        }

        int maxDia = 31;
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            maxDia = 30;
        } else if(mes == 2){
            boolean bissexto = (ano % 400 == 0) || (ano % 4 == 0 && ano % 100 != 0);
            if (bissexto) {
                maxDia = 29;
            } else {
                maxDia = 28;
            }
        }
        return dia <= maxDia;
    }

    public int compara(Data outraData) {
        if (this.ano > outraData.getAno()) return 1;
        if (this.ano < outraData.getAno()) return -1;

        if (this.mes > outraData.getMes()) return 1;
        if (this.mes < outraData.getMes()) return -1;

        if (this.dia > outraData.getDia()) return 1;
        if (this.dia < outraData.getDia()) return -1;

        return 0;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }

    public boolean isBissexto() {
        return (this.ano % 400 == 0) || (this.ano % 4 == 0 && this.ano % 100 != 0);
    }

    public Data clone() {
        return new Data(this.dia, this.mes, this.ano);
    }

    public String getMesExtenso() {
        switch (this.mes) {
            case 1: return "Janeiro";
            case 2: return "Fevereiro";
            case 3: return "Março";
            case 4: return "Abril";
            case 5: return "Maio";
            case 6: return "Junho";
            case 7: return "Julho";
            case 8: return "Agosto";
            case 9: return "Setembro";
            case 10: return "Outubro";
            case 11: return "Novembro";
            case 12: return "Dezembro";
            default: return "Mês inválido";
        }
    }
}
