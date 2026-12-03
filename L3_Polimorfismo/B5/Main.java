package L3_Polimorfismo.B5;

public class Main {
    public static void main(String[] args) {
        // Cria um vetor polimórfico do tipo da superclasse (DespesaMes)
        DespesaMes[] listaDespesas = new DespesaMes[4];

        // Mistura objetos da superclasse (DespesaMes) e da subclasse (DespesaDia)
        listaDespesas[0] = new DespesaMes(3, 450.0f);       // Despesa do mês 3 (Março): R$ 450,00
        listaDespesas[1] = new DespesaDia(12, 3, 120.5f);   // Despesa do dia 12/03 (Março): R$ 120,50
        listaDespesas[2] = new DespesaDia(25, 3, 79.5f);    // Despesa do dia 25/03 (Março): R$ 79,50
        listaDespesas[3] = new DespesaMes(4, 300.0f);       // Despesa do mês 4 (Abril): R$ 300,00

        // Cria o indivíduo passando o CPF e o vetor de despesas
        DespesasIndividuo individuo = new DespesasIndividuo("123.456.789-00", listaDespesas);

        // Consulta o total de Março (mês 3) -> Deve somar 450 + 120.5 + 79.5 = 650.0
        DespesaMes totalMarco = individuo.totalizaMes(3);
        System.out.println("CPF: " + individuo.getCPF());
        System.out.println("Total de despesas no mês " + totalMarco.getMes() + ": R$ " + totalMarco.getValor());

        // Consulta o total de Abril (mês 4) -> Deve retornar 300.0
        DespesaMes totalAbril = individuo.totalizaMes(4);
        System.out.println("Total de despesas no mês " + totalAbril.getMes() + ": R$ " + totalAbril.getValor());

        // Consulta um mês sem despesas (ex: mês 5) -> Deve retornar 0.0
        DespesaMes totalMaio = individuo.totalizaMes(5);
        System.out.println("Total de despesas no mês " + totalMaio.getMes() + ": R$ " + totalMaio.getValor());
    }
}
