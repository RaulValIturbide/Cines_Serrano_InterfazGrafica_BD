package ConexionBD;

import Configuracion.Config;
import Configuracion.ConfigLoad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class ComunServicioCS {
    private final static Config c = ConfigLoad.cargarConfig();
    private final static String url = "jdbc:mysql://" + c.database.host + ":" + c.database.port + "/" + c.database.nombre;

    /**
     * Metodo para realizar Insert,Update,Delete...
     * @param sql
     * @return devuelve el numero de filas Afectadas
     */
    public static int EjecutarActualizar(String sql,Object... parametros)
    {
        int filasAfectadas = 0;
        try (Connection conexion = DriverManager.getConnection(url, c.database.usuario, c.database.password);
             PreparedStatement edicto = conexion.prepareStatement(sql))
        {
            System.out.println("Conexion exitosa");

            for (int i = 0; i < parametros.length; i++)
            {
                edicto.setObject(i + 1, parametros[i]);
            }

            filasAfectadas = edicto.executeUpdate();
        }catch (Exception ex)
        {
            throw new RuntimeException(ex.getMessage());
        }
        return filasAfectadas;
    }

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
        }
        return correcto;
    }
}
