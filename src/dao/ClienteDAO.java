package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ClienteDAO {

    public int crear(String nombre, String cedula, String correo, String telefono) throws SQLException {
        String sql = "INSERT INTO CLIENTES (Nombre, Cedula, Correo, Telefono) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nombre);
            ps.setString(2, cedula);
            ps.setString(3, correo);
            ps.setString(4, telefono);
            ps.executeUpdate();

            try (ResultSet generadas = ps.getGeneratedKeys()) {
                generadas.next();
                return generadas.getInt(1);
            }
        }
    }

    public void listar() throws SQLException {
        String sql = "SELECT IdCliente, Nombre, Cedula, Correo, Telefono FROM CLIENTES ORDER BY Nombre";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.printf("[%d] %-25s | %-12s | %-25s | %s%n",
                        rs.getInt("IdCliente"), rs.getString("Nombre"), rs.getString("Cedula"),
                        rs.getString("Correo"), rs.getString("Telefono"));
            }
        }
    }

    public boolean actualizar(int idCliente, String nombre, String correo, String telefono) throws SQLException {
        String sql = "UPDATE CLIENTES SET Nombre = ?, Correo = ?, Telefono = ? WHERE IdCliente = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setString(3, telefono);
            ps.setInt(4, idCliente);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idCliente) throws SQLException {
        String sql = "DELETE FROM CLIENTES WHERE IdCliente = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            return ps.executeUpdate() > 0;
        }
    }

    public void buscarPorNombre(String texto) throws SQLException {
        String sql = "SELECT IdCliente, Nombre, Cedula, Correo, Telefono FROM CLIENTES "
                + "WHERE Nombre LIKE ? ORDER BY Nombre";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                boolean hayDatos = false;
                while (rs.next()) {
                    hayDatos = true;
                    System.out.printf("[%d] %-25s | %-12s | %-25s | %s%n",
                            rs.getInt("IdCliente"), rs.getString("Nombre"), rs.getString("Cedula"),
                            rs.getString("Correo"), rs.getString("Telefono"));
                }
                if (!hayDatos) {
                    System.out.println("Sin resultados.");
                }
            }
        }
    }
}
