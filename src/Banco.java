import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class Banco {

    //Variables
    private double saldo;
    private int contadorId = 1;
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
        else {
            return false;
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            Transaccion nuevaTransaccion = new Transaccion(this.contadorId++,"Depositar", valor);
            this.transaccionesPendientes.add(nuevaTransaccion);
            System.out.println("Depósito agregado a transacciones pendientes");
        } else {
            System.out.println("El monto a depositar debe ser mayor a 0");
        }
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
        if (this.transaccionesPendientes.isEmpty()) {
            System.out.println("No hay transacciones pendientes.");
            return;
        }

        for (Transaccion t : this.transaccionesPendientes) {
            t.imprimirTransaccion();
            System.out.println("------------------------------------");
        }
    }

    public void mostrarHistorial() {
        //TODO: hacer un for que en cada transacción use el metodo imprimir - Pesqueirence
    }

    public void deshacerTransaccion() {
        //TODO: deshacer lo hecho por la operación y cambiar estado - FERNANDO
    }

}