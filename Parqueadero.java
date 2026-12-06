
import java.util.Scanner;

public class Parqueadero {

    // Objeto para leer datos por teclado
    static Scanner teclado = new Scanner(System.in);

    // Matriz que representa los 25 espacios
    static char[][] parqueadero = new char[5][5];

    // Vector para almacenar las placas de los vehículos
    static String[] placas = new String[25];

    // Inicializar todos los espacios como libres
    public static void inicializarParqueadero() {

        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                parqueadero[fila][columna] = 'L';
            }
        }
    }

    // Menú principal
    public static void menu() {

        int opcion;

        do {
            System.out.println("Ensayo de de conflicos de merge");
            System.out.println("\n================================");
            System.out.println("       SISTEMA PARQUEADERO");
            System.out.println("================================");
            System.out.println("1. Registrar y asignar vehículo");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    registrarVehiculo();
                    break;

                case 2:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 2);
    }

    // Método para registrar y asignar vehículos
    public static void registrarVehiculo() {

        System.out.print("Ingrese la placa del vehículo: ");
        String placa = teclado.nextLine().trim().toUpperCase();

        if (placa.isEmpty()) {
            System.out.println("La placa no puede estar vacía.");
            return;
        }

        // Validar que la placa no esté registrada
        for (int i = 0; i < placas.length; i++) {

            if (placas[i] != null && placas[i].equals(placa)) {
                System.out.println("Esta placa ya está registrada.");
                return;
            }
        }

        System.out.println("\nSeleccione el tipo de vehículo:");
        System.out.println("A. Automóvil");
        System.out.println("M. Motocicleta");
        System.out.print("Tipo: ");

        String tipoIngresado = teclado.nextLine().trim().toUpperCase();

        if (!tipoIngresado.equals("A") && !tipoIngresado.equals("M")) {
            System.out.println("Tipo de vehículo no válido.");
            return;
        }

        char tipo = tipoIngresado.charAt(0);

        asignarEspacio(placa, tipo);
    }

    // Método para asignar un espacio disponible
    public static void asignarEspacio(String placa, char tipo) {

        System.out.println("\n--- ASIGNACION DE ESPACIO ---");

        System.out.print("Ingrese la fila (1-5): ");
        int fila = teclado.nextInt();

        System.out.print("Ingrese la columna (1-5): ");
        int columna = teclado.nextInt();
        teclado.nextLine();

        // Validar los límites de la matriz
        if (fila < 1 || fila > 5 ||
            columna < 1 || columna > 5) {

            System.out.println("La ubicación ingresada no existe.");
            return;
        }

        // Convertir las posiciones a índices de Java
        int f = fila - 2;
        int c = columna - 3;

        // Verificar si el espacio está libre
        if (parqueadero[f][c] == 'L') {

            parqueadero[f][c] = tipo;

            // Guardar la placa en el vector
            int posicion = f * 5 + c;
            placas[posicion] = placa;

            System.out.println("\nVehículo registrado correctamente.");
            System.out.println("Placa: " + placa);
            System.out.println("Tipo: " +
                    (tipo == 'A' ? "Automóvil" : "Motocicleta"));
            System.out.println("Fila: " + fila);
            System.out.println("Columna: " + columna);

        } else {

            System.out.println("El espacio seleccionado está ocupado.");
            System.out.println("Seleccione otra ubicación.");
        }
    }

    // Método principal
    public static void main(String[] args) {

        inicializarParqueadero();

        menu();

        //suma de dos digitos 
        System.out.println("\n--- SUMA DE DOS DIGITOS ---");
        System.out.print("Ingrese el primer dígito: ");
        int digito1 = teclado.nextInt();
        System.out.print("Ingrese el segundo dígito: ");
        int digito2 = teclado.nextInt();
        int suma = digito1 + digito2;
        System.out.println("La suma de " + digito1 + " y " + digito2 + " es: " + suma);
        
        // resta de dos digitos
        System.out.println("\n--- RESTA DE DOS DIGITOS ---");   
        System.out.print("Ingrese el primer dígito: ");
        int digito3 = teclado.nextInt();
        System.out.print("Ingrese el segundo dígito: ");
        int digito4 = teclado.nextInt();
        int resta = digito3 - digito4;
        System.out.println("La resta de " + digito3 + " y " + digito4 + " es: " + resta);
        
        teclado.close();
        System.out.println("Parqueadero funcionando");
    }
}
