import java.util.HashMap;
import java.util.Map;

public abstract class Emenda {
    protected String codigo;
    protected int ano;
    protected String localBeneficiado;
    protected Map<String, Documento> documentos;
    protected Map<String, Convenio> convenios;

    public Emenda(String codigo, int ano, String localBeneficiado) {
        this.codigo = codigo;
        this.ano = ano;
        this.localBeneficiado = localBeneficiado;
        this.documentos = new HashMap<>();
        this.convenios = new HashMap<>();
    }

    public void addDocumento(Documento doc) {
        this.documentos.put(doc.getCodigo(), doc);
    }

    public void addConvenio(Convenio conv) {
        this.convenios.put(conv.toString(), conv);
    }

    public double calculValorTotal(Fase faseValor) {
        double total = 0.0;
        for (Documento doc : this.documentos.values()) {
            if (doc.getFase() == faseDesejada) {
                total += doc.getValor();
            }
        }
        return total;
    }
    
    public abstract void mostrarDados();
}

