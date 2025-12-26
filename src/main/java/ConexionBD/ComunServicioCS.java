package ConexionBD;

import Configuracion.Config;
import Configuracion.ConfigLoad;
import Utilidades.ComboItem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class ComunServicioCS {
    private final static Config c = ConfigLoad.cargarConfig();
    private final static String url = "jdbc:mysql://" + c.database.host + ":" + c.database.port + "/" + c.database.nombre;

    /**
     * Metodo para realizar Insert,Update,Delete...
     * @param sql la consulta que se ejecutará
     * @param parametros Variables introducidas pro el usuario
     * @return devuelve el numero de filas Afectadas
     */
    public static int EjecutarActualizar(String sql,Object... parametros)
    {
        int filasAfectadas = 0;
        try (Connection conexion = DriverManager.getConnection(url, c.database.usuario, c.database.password);
             PreparedStatement edicto = conexion.prepareStatement(sql))
        {
            for (int i = 0; i < parametros.length; i++)
            {
                edicto.setObject(i + 1, parametros[i]);
            }

            filasAfectadas = edicto.executeUpdate();
            
        }catch (Exception ex)
        {
            ex.getMessage();
        }
        return filasAfectadas;
    }
    /**
     * Sirve para metodos como Count(*)...
     * @param sql la consulta
     * @param parametros los parametros
     * @return devuelve el numero de filas
     */
    public static int EjecutarContar(String sql,Object... parametros){
        int resultado = 0;
        try(Connection conexion = DriverManager.getConnection(url,c.database.usuario,c.database.password);
                PreparedStatement edicto = conexion.prepareStatement(sql)){
            
            for(int i = 0; i < parametros.length; i++){
                edicto.setObject(i + 1 ,parametros[i]);
            }
            ResultSet rs = edicto.executeQuery();
            if(rs.next()){
                resultado = rs.getInt(1);
            }
        }catch(Exception ex){
            throw new RuntimeException(ex.getMessage());
        }
        return resultado;
    }

    /**
     * Metodo para ejecutar la creación de Tablas, base de datos  ...
     * @param sql
     * @return devuelve true si la consulta se ha ejecutado con éxito o false si ha fallado
     */
    public static boolean Ejecutar(String sql)
    {
        boolean correcto;
        try(Connection conexion = DriverManager.getConnection(url,c.database.usuario,c.database.password);
            Statement edicto = conexion.createStatement())
        {
             edicto.execute(sql);
             correcto = true;
        }catch (Exception ex)
        {
            correcto = false;
            ex.getMessage();
        }
        return correcto;
    }
    
    public static DefaultTableModel ObtenerTabla(String sql) {
        DefaultTableModel modelo = new DefaultTableModel();

        try (Connection conexion = DriverManager.getConnection(url, c.database.usuario, c.database.password); 
                Statement st = conexion.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            ResultSetMetaData meta = rs.getMetaData();
            int columnas = meta.getColumnCount();

            for (int i = 1; i <= columnas; i++) {
                modelo.addColumn(meta.getColumnLabel(i));
            }
            
            while (rs.next()) {
                Object[] fila = new Object[columnas];
                for (int i = 0; i < columnas; i++) {
                    fila[i] = rs.getObject(i + 1);
                }
                modelo.addRow(fila);
            }
        } catch (Exception ex) {
            throw new RuntimeException("Error al obtener tabla: " + ex.getMessage());
        }
        return modelo;
    }

    public static ArrayList<ComboItem> RellenarComboBox(String sql) {
        ArrayList<ComboItem> lista = new ArrayList<>();
        try (Connection conexion = DriverManager.getConnection(url, c.database.usuario, c.database.password);
                Statement st = conexion.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int Identificador = rs.getInt(1);
                String Texto = rs.getString(2);
                lista.add(new ComboItem(Identificador, Texto));
            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
        return lista;
    }
    
        /**
     * Metodo si no existe la base de datos o las tablas para que se autocreen
     */
   public static void HardcodearBBDD() {
    String urlServidor = "jdbc:mysql://localhost:3306/?serverTimezone=UTC";
    String usuario = "root";
    String password = "";

    try (Connection conn = DriverManager.getConnection(urlServidor, usuario, password);
         Statement edicto = conn.createStatement()) {

        // 1. Crear la base de datos si no existe
        edicto.executeUpdate("CREATE DATABASE IF NOT EXISTS cines_serrano");
        System.out.println("Base de datos creada");

        // 2. Conectarse a la base de datos recién creada
        try (Connection connDB = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cines_serrano?serverTimezone=UTC",
                usuario, password);
             Statement stmtDB = connDB.createStatement()) {

            // 3. Crear tabla Peliculas si no existe
            stmtDB.executeUpdate("""
                CREATE TABLE IF NOT EXISTS peliculas (
                    ID INT AUTO_INCREMENT PRIMARY KEY,
                    Nombre VARCHAR(100) NOT NULL,
                    Autor VARCHAR (100) NOT NULL,
                    CalificacionEdad Int(2) NOT NULL
                )
            """);

            // 4. Crear tabla Salas si no existe
            stmtDB.executeUpdate("""
                CREATE TABLE IF NOT EXISTS salas (
                    ID INT AUTO_INCREMENT PRIMARY KEY,
                    Nombre VARCHAR(100) NOT NULL,
                    PeliculaID INT,
                    CapacidadSala INT NOT NULL,
                    FOREIGN KEY (PeliculaID) REFERENCES peliculas(ID)
                )
            """);

            System.out.println("Tablas verificadas/creadas.");
        }

    } catch (SQLException e) {
        System.err.println("Error al crear la base de datos o tablas: " + e.getMessage());
    }
}


}

