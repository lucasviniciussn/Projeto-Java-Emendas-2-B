import java.util.List;

public class EmendaComissao extends Emenda {
    private String nomeComissao;
    private String comissaoLink;
    private List<String> parlamentares;
    private String linkAtividades;
    private String parlamentarSugestor;

    public EmendaComissao(String comissaoLink, String codigo, int ano, String localBeneficiado, String nomeComissao, List<String> parlamentares, String parlamentarSugestor, String linkAtividades) {
        super(codigo, ano, localBeneficiado);
        this.nomeComissao = nomeComissao;
        this.parlamentares = parlamentares;
        this.parlamentarSugestor = parlamentarSugestor;
        this.linkAtividades = linkAtividades;
        this.comissaoLink = comissaoLink;
    }

    @Override
    public void mostrarDados() {
        System.out.println("Código: " + this.codigo);
        System.out.println("Ano: " + this.ano);
        System.out.println("Local Beneficiado: " + this.localBeneficiado);
        System.out.println("Comissão: " + this.nomeComissao);
        System.out.println("Link das Atividades: " + this.linkAtividades);
        System.out.println("Link da Comissão: " + this.comissaoLink);
        System.out.println("Parlamentares Assinantes: " + this.parlamentares);
        System.out.println("Parlamentar Que Sugeriu: " + this.parlamentarSugestor);
        imprimirDetalhesFinanceiros();
    }
    
    private void imprimirDetalhesFinanceiros() {
        System.out.println("\nDocumentos Relacionados:");
        for (Documento doc : documentos.values()) {
            System.out.println(doc);
        }
        
        System.out.println("\nConvênios Relacionados:");
        for (Convenio conv : convenios.values()) {
            System.out.println(conv);
        }

        System.out.println("\nResumo Financeiro (Calculado):");
        System.out.printfln("Total Empenhado: R$ %", calcularValorTotalPorFase(Fase.empenho));
        System.out.printfln("Total Liquidado: R$ %", calcularValorTotalPorFase(Fase.liquidacao));
        System.out.printfln("Total Pago: R$ %", calcularValorTotalPorFase(Fase.pagamento));

    }
}