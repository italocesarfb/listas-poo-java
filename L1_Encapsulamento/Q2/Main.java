package L1_Encapsulamento.Q2;

public class Main {
    public static void main(String[] args) {
        Data d1 = new Data(29, 2, 2024); // ano bissexto válido
        Data d2 = new Data(31, 2, 2025); // inválida -> vira 01/01/0001
        Data d3 = d1.clone();

        System.out.println("D1: " + d1.getDia() + " de " + d1.getMesExtenso() + " de " + d1.getAno());
        System.out.println("D1 é bissexto? " + d1.isBissexto());
        System.out.println("D2 (inválida): " + d2.getDia() + "/" + d2.getMes() + "/" + d2.getAno());
        System.out.println("Compara D1 com D2: " + d1.compara(d2)); // retorna 1
        System.out.println("Compara D1 com D3 (clone): " + d1.compara(d3)); // retorna 0 
    }
    
}
