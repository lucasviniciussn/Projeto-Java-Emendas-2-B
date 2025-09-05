import java.util.Date;

public class Documento {
    private String codigo;
    private Date data;
    private Fase fase;
    private double valor;

    public Documento(String codigo, Date data, Fase fase, double valor) {
        this.codigo = codigo;
        this.data = data;
        this.fase = fase;
        this.valor = valor;
    }

    public String getCodigo() { 
        return codigo; 
    }
    
    public Fase getFase() { 
        return fase; 
    }
    
    public double getValor() { 
        return valor; 
    }

    @Override
    public String toString() {
        return String.format("  -> Código: %s ; Data: %s ; Fase: %s ; Valor: R$ %.2f",
                codigo, data.toString(), fase, valor);
    }
}