public class EmendaIndividual extends Emenda {
    private String autor;
    private String tipoTransferencia;

    public EmendaIndividual(String codigo, int ano, String localBeneficiado, String beneficiario, String autor, String tipoTransferencia) {
        super(codigo, ano, localBeneficiado);
        this.autor = autor;
        this.tipoTransferencia = tipoTransferencia;
    }

    @Override
    public void mostrarDados() {
        System.out.println("Código: " + this.codigo);
        System.out.println("Ano: " + this.ano);
        System.out.println("Local Beneficiado: " + this.localBeneficiado);
        System.out.println("Autor: " + this.autor);
        System.out.println("Tipo de Transferência: " + this.tipoTransferencia);
        imprimirDetalhesFinanceiros();
    }
    
    private void imprimirDetalhesFinanceiros() {
        System.out.println("\nDocumentos Relacionados:");
        for (Documento doc : documentos.values()) {
            System.out.println(doc);
        }
        
        System.out.println("\nConvênios Relacionados:");
        for (Documento conv : convenios.values()) {
            System.out.println(conv);
        }

        System.out.println("\nResumo Financeiro (Calculado):");
        System.out.printf("Total Empenhado: R$ %\n", calcularValorTotal(Fase.empenho));
        System.out.printf("Total Liquidado: R$ %\n", calcularValorTotal(Fase.liquidacao));
        System.out.printf("Total Pago: R$ %\n", calcularValorTotal(Fase.pagamento));
    }
}