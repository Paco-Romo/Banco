
void main() {
    Scanner input = new Scanner(System.in);
    Banco banco = new Banco();
    int opcion;

    while (true) {

        System.out.println(
                "\n====================================\n" +
                        "       SISTEMA BANCARIO\n" +
                        "====================================\n" +
                        "1.- Registrar deposito\n" +
                        "2.- Registrar retiro\n" +
                        "3.- Procesar siguiente transaccion\n" +
                        "4.- Mostrar transacciones pendientes\n" +
                        "5.- Mostrar historial de transacciones\n" +
                        "6.- Consultar saldo disponible\n" +
                        "7.- Deshacer ultima transaccion procesada\n" +
                        "8.- Salir\n" +
                        "Seleccione una opcion:"
        );

        try {
            opcion = input.nextInt();
            input.nextLine();
        } catch (InputMismatchException e) {
            input.nextLine();
            System.out.println("Ingresa un numero valido");
            continue;
        }

        switch (opcion) {

            case 1: {

                double monto = pedirMonto();

                banco.depositar(monto);

                System.out.println("\nDeposito registrado correctamente");
                System.out.println("La transacción quedó pendiente de procesamiento");

                espera();
                break;
            }

            case 2: {

                double monto = pedirMonto();

                banco.retirar(monto);

                System.out.println("\nRetiro registrado correctamente");
                System.out.println("La transaccion quedo pendiente de procesamiento");

                espera();
                break;
            }

            case 3: {

                banco.procesarTransacciones();

                espera();
                break;
            }

            case 4: {

                System.out.println("\n===== TRANSACCIONES PENDIENTES =====");

                banco.mostrarTransaccionesPendientes();

                espera();
                break;
            }

            case 5: {

                System.out.println("\n===== HISTORIAL DE TRANSACCIONES =====");

                banco.mostrarHistorial();

                espera();
                break;
            }

            case 6: {

                System.out.println("\n===== SALDO DISPONIBLE =====");

                System.out.println("Saldo actual: $" + banco.consultarSaldo());

                espera();
                break;
            }

            case 7: {

                System.out.println("\n===== DESHACER TRANSACCION =====");

                banco.deshacerTransaccion();

                espera();
                break;
            }

            case 8: {

                System.out.println("\nGracias por utilizar el sistema bancario");
                System.out.println("Saliendo...");

                return;
            }

            default: {

                System.out.println("Ingresa una opcion valida");
                break;
            }
        }
    }
}

public static double pedirMonto() {

    Scanner input = new Scanner(System.in);
    double monto;

    while (true) {

        System.out.println("Ingresa el monto de la operacion:");

        try {

            monto = input.nextDouble();
            input.nextLine();

            if (monto > 0) {
                break;
            }

            System.out.println("El monto debe ser mayor a cero");

        } catch (InputMismatchException e) {

            input.nextLine();
            System.out.println("Ingresa un monto valido");

        }
    }

    return monto;
}

public static void espera() {

    Scanner input = new Scanner(System.in);

    System.out.println("\nPresione ENTER para continuar");
    input.nextLine();
}


