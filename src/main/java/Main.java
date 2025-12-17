import ConexionBD.ComunServicioCS;
import Configuracion.Config;
import Configuracion.ConfigLoad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Main {
    public static void main(String[] args)
    {
        String sql = " INSERT INTO PRUEBA(DNI) VALUES(?) ";


        int filasAfectadas = ComunServicioCS.EjecutarActualizar(sql,"73448492Q");

        if(filasAfectadas > 0)
        {
            System.out.println("Registro agregado con exito");
        }
        else
        {
            System.out.println("Error agregando el registro");
        }
    }
}
