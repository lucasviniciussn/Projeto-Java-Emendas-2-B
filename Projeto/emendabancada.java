import java.util.List;

public class EmendaBancada extends Emenda {
    private String bancada;
    private List<String> parlamentares;
    private String autor;
    private String linkAta;

    public EmendaBancada(String codigo, int ano, String localBeneficiado, String bancada, List<String> parlamentares, String autor, String linkAta) {
        super(codigo, ano, localBeneficiado);
        this.bancada = bancada;
        this.parlamentares = parlamentares;
        this.autor = autor;
        this.linkAta = linkAta;
    }

    @Override
    public void mostrarDados() {
        System.out.println("Código: " + this.codigo);
        System.out.println("Ano: " + this.ano);
        System.out.println("Local Beneficiado: " + this.localBeneficiado);
        System.out.println("Bancada: " + this.bancada);
        System.out.println("Autor da Sugestão: " + this.autor);
        System.out.println("Link da Ata: " + this.linkAta);
        System.out.println("Parlamentares Assinantes: " + this.parlamentares);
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