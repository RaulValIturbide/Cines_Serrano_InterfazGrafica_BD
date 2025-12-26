package Configuracion;

public class Config
{
    public BaseDatos database;

    public static class BaseDatos
    {
        public String host;
        public int port;
        public String nombre;
        public String usuario;
        public String password;
    }
}

