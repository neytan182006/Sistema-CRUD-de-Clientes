package app;

import dao.ClienteDAO;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final Scanner TECLADO = new Scanner(System.in);
    private static final ClienteDAO clienteDAO = new ClienteDAO();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            try {
                switch (opcion) {
                    case 1 -> clienteDAO.listar();
                    case 2 -> crearCliente();
                    case 3 -> actualizarCliente();
                    case 4 -> eliminarCliente();
                    case 5 -> buscarCliente();
                    case 0 -> System.out.println("Hasta luego.");
                    default -> System.out.println("Opcion invalida.");
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA CRUD DE CLIENTES ===");
        System.out.println("1. Listar clientes");
        System.out.println("2. Crear cliente");
        System.out.println("3. Actualizar cliente");
        System.out.println("4. Eliminar cliente");
        System.out.println("5. Buscar cliente por nombre");
        System.out.println("0. Salir");
    }

    private static void crearCliente() throws SQLException {
        System.out.print("Nombre: ");
        String nombre = TECLADO.nextLine();
        System.out.print("Cedula: ");
        String cedula = TECLADO.nextLine();
        System.out.print("Correo: ");
        String correo = TECLADO.nextLine();
        System.out.print("Telefono: ");
        String telefono = TECLADO.nextLine();

        int id = clienteDAO.crear(nombre, cedula, correo, telefono);
        System.out.println("Cliente creado con id " + id);
    }

    private static void actualizarCliente() throws SQLException {
        int id = leerEntero("Id del cliente: ");
        System.out.print("Nuevo nombre: ");
        String nombre = TECLADO.nextLine();
        System.out.print("Nuevo correo: ");
        String correo = TECLADO.nextLine();
        System.out.print("Nuevo telefono: ");
        String telefono = TECLADO.nextLine();

        boolean actualizado = clienteDAO.actualizar(id, nombre, correo, telefono);
        System.out.println(actualizado ? "Cliente actualizado." : "No existe un cliente con ese id.");
    }

    private static void eliminarCliente() throws SQLException {
        int id = leerEntero("Id del cliente a eliminar: ");
        boolean eliminado = clienteDAO.eliminar(id);
        System.out.println(eliminado ? "Cliente eliminado." : "No existe un cliente con ese id.");
    }

    private static void buscarCliente() throws SQLException {
        System.out.print("Texto a buscar: ");
        String texto = TECLADO.nextLine();
        clienteDAO.buscarPorNombre(texto);
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!TECLADO.hasNextInt()) {
            System.out.print("Ingrese un numero valido: ");
            TECLADO.next();
        }
        int valor = TECLADO.nextInt();
        TECLADO.nextLine();
        return valor;
    }
}
