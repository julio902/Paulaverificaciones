
package views;

import java.util.Scanner;
import controllers.UsuarioController;
import models.Usuario;

public class MenuLogin {
    private final Scanner scanner = new Scanner(System.in);
    private final UsuarioController usuarioController = new UsuarioController();

    public void mostrarLogin() {
        int intentos = 0;
        final int MAX_INTENTOS = 3;

        System.out.println("=== SISTEMA DE INVENTARIO ===");

        while (intentos < MAX_INTENTOS) {
            System.out.print("Usuario: ");
            String user = scanner.nextLine().trim();

            System.out.print("Contraseña: ");
            String password = scanner.nextLine().trim();

            // Validación de campos vacíos
            if (user.isEmpty() || password.isEmpty()) {
                System.out.println("Usuario y contraseña no pueden estar vacíos.\n");
                intentos++;
                continue;
            }

            Usuario u = usuarioController.verificarUsuario(user, password);

            if (u != null) {
                System.out.println("\n Bienvenido, " + u.getUser() + " (" + u.getRol() + ")\n");

                switch (u.getRol().toLowerCase()) {
                    case "administrador" -> new MenuAdministrador().mostrarMenu(u);
                    case "almacenista" -> new MenuAlmacenista().mostrarMenu(u);
                    case "vendedor" -> new MenuVendedor().mostrarMenu(u);
                    default -> System.out.println("Rol no reconocido.");
                }
                return; // Salir del método si el login fue exitoso
            } else {
                System.out.println(" Credenciales incorrectas.\n");
                intentos++;
            }
        }

        System.out.println(" Demasiados intentos fallidos. El programa se cerrará.");
        System.exit(0);
    }
}
