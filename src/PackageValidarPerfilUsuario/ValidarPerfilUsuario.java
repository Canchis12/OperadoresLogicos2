package PackageValidarPerfilUsuario;

import java.util.Scanner;

public class ValidarPerfilUsuario {

    public static void validarPerfilUsuario (String[] args) {

    Scanner scanner = new Scanner(System.in);

    String nombreUsuario;
    int edad;
    double saldoCuenta;
    boolean esPremium = true;

        System.out.println("Ingrese el Nombre del Usuario");
        nombreUsuario = scanner.nextLine();
        scanner.nextLine();

        System.out.println("Ingrese la edad");
        edad = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Ingrese el saldo de la cuenta");
        saldoCuenta = scanner.nextDouble();
        scanner.nextLine();

        boolean accesoExclusivo = (edad > 18 )&& esPremium;

        System.out.println("El Acceso exclusivo es: " + accesoExclusivo);

        boolean calificaPromocion = (saldoCuenta > 1000 || edad < 25);
        //System.out.println("Ingrese si es Premium");

        System.out.println("La calificacion de la promocion es: " + calificaPromocion);

        boolean perfilIncompleto = (saldoCuenta == 0) || (!nombreUsuario.equals("invitado"));

        System.out.println("El perfil esta incompleto" + perfilIncompleto);

        boolean perfilActivoTotal = (!perfilIncompleto) && (accesoExclusivo ||calificaPromocion);

        System.out.println("El perfil esta activo: " + perfilActivoTotal);


    }

}
