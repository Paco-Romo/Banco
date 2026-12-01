import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class Banco {

    //Variables
    private double saldo;
    private Stack<Transaccion> historial = new Stack<>();
    private Queue<Transaccion> transaccionesPendientes = new LinkedList<>();

    public Banco() {
        this.saldo = 1000;
    }

    public double consultarSaldo() {
        return this.saldo;
    }

    public boolean validarSaldo(double valor) {
        if (this.saldo >= valor) {
            return true;
        }
        else  {
            return false;
        }
    }

    public void depositar(double valor) {
        //Todo: crear una transacción que deposite dinero - Tung Tung Zahet
    }

    public void retirar(double valor) {
        //Todo: crear una transacción que retire dinero - Pesqueirence



    }

    public void procesarTransacciones() {
        //TODO: procesar la transacción, modificar saldo, cambiar estado, etc - FERNANDO
        //Usa este switch
        // switch (this.transaccionesPendientes.peek().getEstado()) {}
    }

    public void mostrarTransaccionesPendientes() {
        //TODO: hacer un for que en cada transacción use el metodo imprimir - Tung Tung Zahet
    }

    public void mostrarHistorial() {
        //TODO: hacer un for que en cada transacción use el metodo imprimir - Pesqueirence
    }

    public void deshacerTransaccion() {
        //TODO: deshacer lo hecho por la operación y cambiar estado - FERNANDO
    }


}
