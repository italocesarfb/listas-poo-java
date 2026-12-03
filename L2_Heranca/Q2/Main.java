package L2_Heranca.Q2;

public class Main {
    public static void main(String[] args) {
        // Cria um lote com 3 equipamentos, começando no mês 1 (Janeiro)
        EquipamentoCorrigido lote1 = new EquipamentoCorrigido(3, 1);

        // Preenche os valores (preços) usando o método herdado da superclasse Equipamento
        lote1.setValor(0, 1000); // Equipamento 0: R$ 1.000
        lote1.setValor(1, 2000); // Equipamento 1: R$ 2.000
        lote1.setValor(2, 3000); // Equipamento 2: R$ 3.000

        // Preenche os meses de compra de cada equipamento
        lote1.setMesCompra(0, 1); // Comprado em Janeiro (mês 1)
        lote1.setMesCompra(1, 2); // Comprado em Fevereiro (mês 2)
        lote1.setMesCompra(2, 1); // Comprado em Janeiro (mês 1)

        System.out.println("=== Valores iniciais do Lote 1 ===");
        imprimirLote(lote1);

        // 1ª chamada de corrige (10%): mês corrente é 1 (Janeiro).
        // Deve corrigir apenas os equipamentos 0 e 2, e avançar o mês corrente para 2.
        lote1.corrige(10);
        System.out.println("\n=== Após 1ª correção de 10% (Janeiro) ===");
        imprimirLote(lote1);

        // 2ª chamada de corrige (20%): mês corrente agora é 2 (Fevereiro).
        // Deve corrigir apenas o equipamento 1, e avançar o mês corrente para 3.
        lote1.corrige(20);
        System.out.println("\n=== Após 2ª correção de 20% (Fevereiro) ===");
        imprimirLote(lote1);

        // Testando o método substitui()
        EquipamentoCorrigido lote2 = new EquipamentoCorrigido(3, 1);
        lote2.setValor(0, 500);
        lote2.setValor(1, 600);
        lote2.setValor(2, 700);
        lote2.setMesCompra(0, 5);
        lote2.setMesCompra(1, 6);
        lote2.setMesCompra(2, 7);

        lote1.substitui(lote2);
        System.out.println("\n=== Lote 1 após substituir pelos dados do Lote 2 ===");
        imprimirLote(lote1);
    }

    // Método auxiliar para exibir todos os equipamentos do lote sem repetir código
    private static void imprimirLote(EquipamentoCorrigido lote) {
        for (int i = 0; i < lote.getNumeroEquipamentos(); i++) {
            System.out.println("Equipamento " + i + " | Valor: R$ " + lote.getValor(i)
                    + " | Mês de compra: " + lote.getMesCompra(i));
        }
    }
}