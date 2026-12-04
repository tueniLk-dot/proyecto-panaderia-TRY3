package com.duoc.panaderia.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionDB {
    private static final String URL = "jdbc:oracle:thin:@//localhost:1522/FREEPDB1"; // LOCAL HOST EN 1522, MI PC NO ME DEJA USAR EL 1521
    private static final String USER = "system";
    private static final String PASS = "TuPassword123";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        try (
                Connection con = ConexionDB.obtenerConexion()
        ) {
            System.out.println("Exito al conectar");
             ConexionDB.crearTablaProductos();
        } catch (SQLException e) {
            System.out.println("Error al conectar");
        }
    }

    // Una sola tabla persiste Producto y sus subclases. La columna "categoria" es el discriminador.
    private static void crearTablaProductos() {
        String DDL =
                "CREATE TABLE productos ("
                        + "id NUMBER GENERATED always AS IDENTITY PRIMARY KEY, "
                        + "descripcion VARCHAR2(100) NOT NULL, "
                        + "vegano BOOLEAN DEFAULT FALSE NOT NULL, "
                        + "stock NUMBER(6) DEFAULT 0 NOT NULL, "
                        + "precio BINARY_DOUBLE NOT NULL, "
                        + "esIntegral BOOLEAN DEFAULT FALSE NOT NULL, "
                        + "tipoPan VARCHAR2(20), "
                        + "llevaRelleno BOOLEAN DEFAULT FALSE NOT NULL, "
                        + "sabor VARCHAR2(20), "
                        + "categoria VARCHAR2(20) NOT NULL, "
                        + "CONSTRAINT ck_productos_categoria CHECK (categoria IN ('pan', 'pastel')), "
                        + "CONSTRAINT ck_productos_stock CHECK (stock >= 0), "
                        + "CONSTRAINT ck_productos_precio CHECK (precio > 0), "
                        + "CONSTRAINT ck_productos_pan CHECK (categoria <> 'pan' OR "
                        + "(tipoPan IN ('Marraqueta', 'Hallulla', 'Molde') AND sabor IS NULL)), "
                        + "CONSTRAINT ck_productos_pastel CHECK (categoria <> 'pastel' OR "
                        + "(sabor IN ('Chocolate', 'Vainilla', 'Frutilla') AND tipoPan IS NULL))"
                        + ")";
        try (
                Connection con = ConexionDB.obtenerConexion();
                Statement st = con.createStatement();
        ) {
            st.execute(DDL);
            System.out.println("Exito al crear Tabla de productos");
        } catch (SQLException e) {
            System.out.println("Error intentando crear Tabla productos: " + e.getMessage());
        }
    }

    private static void eliminarTablaProductos() {
        // PURGE evita que la tabla quede en la papelera de reciclaje de Oracle
        String DDL = "DROP TABLE productos PURGE";
        try (
                Connection con = ConexionDB.obtenerConexion();
                Statement st = con.createStatement();
        ) {
            st.execute(DDL);
            System.out.println("Exito al eliminar Tabla de productos");
        } catch (SQLException ex) {
            // Si la tabla no existía previamente, Oracle lanzará ORA-00942
            System.out.println("Aviso al eliminar Tabla productos: " + ex.getMessage());
        }
    }
}
