package entrega;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TallerCorreccion {

    // CORRECCIÓN: Logger debe ser static y final. Se usa para reemplazar System.out
    private static final Logger logger = Logger.getLogger(TallerCorreccion.class.getName());
    // CORRECCIÓN: "Random" objects should be reused. Lo hacemos estático.
    private static final SecureRandom random = new SecureRandom();

    public void readDataFromFile(String filePath) throws IOException {
        File file = new File(filePath);

        try (FileInputStream fis = new FileInputStream(file)) {
            // Simulación de lectura de datos
            byte[] buffer = new byte[1024];
            while (fis.read(buffer) != -1) {
                // Proceso de datos...
            }
        } catch (IOException e) {
            // CORRECCIÓN: Reemplazado e.printStackTrace() por logger
            logger.log(Level.SEVERE, "Error al leer el archivo", e);
        }
    }

    public String generatePasswordToken() {
        // CORRECCIÓN: Usamos la instancia constante RANDOM
        long base = random.nextLong();
        return Constante.TEMP_TOKEN + base;
    }

    // 3. Code Smell (MAJOR): Complejidad Ciclomática Alta (S138)
    // Este metodo es excesivamente complejo y tiene demasiados puntos de decisión anidados.
    public String checkUserAccessLevel(String username, int roleId, boolean isActive, boolean isTrial, int loginAttempts) {
        String accessStatus = "";
        int opcion = 0;

        HashMap<Integer, String> opciones = new HashMap<>();
        opciones.put(1,UtilitarioAccesos.validarAccesoAdministrador(loginAttempts) );
        opciones.put(2,UtilitarioAccesos.validarAccesoManager(username, isTrial) );
        accessStatus = opciones.get(roleId);
        logger.info("Iniciando validación de acceso");

        if (isActive) {
            if(opcion == 1){
                accessStatus = (loginAttempts < 5) ? "FULL_ADMIN_ACCESS" : "LOCKED_OUT";
            }
        } else {
            accessStatus = "ACCOUNT_INACTIVE";
        }

        return accessStatus;
    }

    // 4. Code Smell (MINOR): Verificación de Colecciones Ineficiente (S1155)
    public boolean checkEmptyList(List<String> items) {
        // 🔥 CODE SMELL: Collection.isEmpty() should be used to test for emptiness (S1155)

        // CORRECCIÓN: Ahora usa isEmpty() y verifica nulidad
        return items == null || items.isEmpty();
        
        // Solución: Usar el Quick-Fix de SonarLint para reemplazar items.size() == 0 por items.isEmpty().
    }

    public boolean validateCredentials(String user, String pass) {
        return user == null || user.isEmpty() || pass == null || pass.isEmpty();
     }
}