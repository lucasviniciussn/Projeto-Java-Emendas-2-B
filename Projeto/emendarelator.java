public class EmendaRelator extends Emenda {
    private String relator;
    private String indicador;
    private String beneficiario;
    private String autor;

    public EmendaRelator(String relator, String indicador, int ano, String localBeneficiado, String beneficiario, String autor, String codigo) {
        super(codigo, ano, localBeneficiado);
        this.relator = relator;
        this.autor = autor;
        this.indicador = indicador;
        this.beneficiario = beneficiario;
    }

    @Override
    public void mostrarDados() {
        System.out.println("Código: " + this.codigo);
        System.out.println("Ano: " + this.ano);
        System.out.println("Local Beneficiado: " + this.localBeneficiado);
        System.out.println("Relator: " + this.relator);
        System.out.println("Autor " + this.autor);
        System.out.println("Indicação de: " + this.indicador);
        System.out.println("Quem irá se beneficiar: " + this.beneficiario);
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