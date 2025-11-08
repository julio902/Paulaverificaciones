
package utils;

import java.util.regex.Pattern;

public class UsuarioValidators {

    // Validar que el campo no esté vacío
    public static boolean campoNoVacio(String campo) {
        return campo != null && !campo.trim().isEmpty();
    }

    // Validar formato de correo electrónico
    public static boolean validarCorreo(String correo) {
        if (!campoNoVacio(correo)) return false;

        String regexCorreo = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(regexCorreo);
        return pattern.matcher(correo).matches();
    }

    // Validar contraseña segura
    public static boolean validarContrasena(String contrasena) {
        if (!campoNoVacio(contrasena)) return false;

        String regexContrasena =
                "^(?=.*[a-z])" +        // al menos una letra minúscula
                "(?=.*[A-Z])" +         // al menos una letra mayúscula
                "(?=.*\\d)" +           // al menos un dígito
                "(?=.*[@$!%*?&._-])" +  // al menos un carácter especial
                "[A-Za-z\\d@$!%*?&._-]{8,}$"; // mínimo 8 caracteres

        Pattern pattern = Pattern.compile(regexContrasena);
        return pattern.matcher(contrasena).matches();
    }

    // Validar nombre de usuario (opcional)
    public static boolean validarNombreUsuario(String nombre) {
        if (!campoNoVacio(nombre)) return false;

        String regexNombre = "^[a-zA-Z0-9_]{3,15}$";
        return Pattern.matches(regexNombre, nombre);
    }

    // Validar número de teléfono (opcional)
    public static boolean validarTelefono(String telefono) {
        if (!campoNoVacio(telefono)) return false;

        String regexTelefono = "^[0-9\\-]{7,15}$";
        return Pattern.matches(regexTelefono, telefono);
    }
}

