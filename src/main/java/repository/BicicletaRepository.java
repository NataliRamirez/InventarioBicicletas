package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Bicicleta;

public class BicicletaRepository {
    public void agregarBicicleta(Bicicleta bici) {
        String sql = "INSERT INTO bicicleta (nombre, marca, tipo, color, precio, estado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
                PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
            preparedStatement.setString(1, bici.getNombre());
            preparedStatement.setString(2, bici.getMarca());
            preparedStatement.setString(3, bici.getTipo());
            preparedStatement.setString(4, bici.getColor());
            preparedStatement.setDouble(5, bici.getPrecio());
            preparedStatement.setInt(6, bici.getEstado());
            preparedStatement.executeUpdate();
            System.out.println("Bicicleta agregada de manera correcta");

        } catch (Exception e) {
            System.out.println("Error, no se pudo agregar la Bicicleta");
            e.printStackTrace();
        }
    }

    public List<Bicicleta> mostrarBicicletas() {
        List<Bicicleta> bicicletas = new ArrayList<>();
        String sql = "SELECT id, nombre, marca, tipo, color, precio, estado FROM bicicleta";

        try (Connection conn = Conexion.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Bicicleta b = new Bicicleta(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("marca"),
                        rs.getString("tipo"),
                        rs.getString("color"),
                        rs.getDouble("precio"),
                        rs.getInt("estado"));
                bicicletas.add(b);
            }
        } catch (Exception e) {
            System.out.println("Error de consulta");
            e.printStackTrace();
        }

        return bicicletas;
    }

    public Bicicleta mostrarBici(String nombre) {
        Bicicleta bici = null;
        String sql = "SELECT * FROM bicicleta WHERE nombre = ?";

        try (Connection conn = Conexion.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                bici = new Bicicleta(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("marca"),
                        rs.getString("tipo"),
                        rs.getString("color"),
                        rs.getDouble("precio"),
                        rs.getInt("estado"));
            }

        } catch (Exception e) {
            System.out.println("Error al buscar bicicleta");
            e.printStackTrace();
        }

        return bici;
    }

    public static void eliminarBicicleta(int id) {
        String sql = "DELETE FROM bicicleta WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Bicicleta eliminada!");
            } else {
                System.out.println("Bicicleta no encontrada");
            }

        } catch (Exception e) {
            System.out.println("Error al eliminar la bici");
            e.printStackTrace();
        }
    }

    public static void actualizarBicicleta(Bicicleta bici) {
        String sql = "UPDATE bicicleta SET nombre = ?, marca = ?, tipo = ?, color = ?, precio = ?, estado = ? WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bici.getNombre());
            ps.setString(2, bici.getMarca());
            ps.setString(3, bici.getTipo());
            ps.setString(4, bici.getColor());
            ps.setDouble(5, bici.getPrecio());
            ps.setInt(6, bici.getEstado());
            ps.setInt(7, bici.getId());

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Bicicleta actualizada exitosamente :D");
            } else {
                System.out.println("Bicicleta no encontrada");
            }

        } catch (Exception e) {
            System.out.println("Error al actualizar la bici");
            e.printStackTrace();
        }
    }

    public void comprarBicicleta(int id) {
        String sql = "UPDATE bicicleta SET estado = 0 WHERE id = ? AND estado = 1";

        try (Connection conn = Conexion.getConnection();
                PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            int filasAfectadas = preparedStatement.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Bicicleta comprada exitosamente. Estado cambiado a 'Vendida'.");
            } else {
                System.out.println("No se pudo realizar la compra. La bicicleta no existe o ya fue vendida.");
            }

        } catch (Exception e) {
            System.out.println("Error al comprar la bicicleta");
            e.printStackTrace();
        }
    }
}
