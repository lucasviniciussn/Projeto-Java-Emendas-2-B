public class Convenio {
    private String numero;
    private String objeto;
    private double valor;

    public Convenio(String numero, String objeto, double valor) {
        this.numero = numero;
        this.objeto = objeto;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return String.format("  -> Convênio [%s] | Objeto: %s | Valor: R$ %.2f",
                numero, objeto, valor);
    }
}