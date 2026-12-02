public class Transaccion {

    //Variables
    private int identificador;
    private String estado;
    private String tipo;
    private double monto;

    public Transaccion(int identificador, String tipo, double monto) {
        this.identificador = identificador;
        this.tipo = tipo;
        estado = "Pendiente";
        this.monto = monto;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado(){
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getMonto() {
        return monto;
    }

    public void imprimirTransaccion() {
        System.out.println(
                "Identificador: \t" + identificador +
                "\nEstado: \t\t"+estado+
                "\nTipo: \t\t\t"+tipo+
                "\nMonto: \t\t\t"+monto);
    }

}
