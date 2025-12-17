package Configuracion;
import com.google.gson.Gson;
import java.io.InputStream;
import java.io.InputStreamReader;

public class ConfigLoad {

    public static Config cargarConfig()
    { try { InputStream input = ConfigLoad.class.getClassLoader().getResourceAsStream("config.json");
        if (input == null) {
            throw new RuntimeException("No se encontró config.json en resources");
        }
        return new Gson().fromJson(new InputStreamReader(input), Config.class);

    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
    }
    
}