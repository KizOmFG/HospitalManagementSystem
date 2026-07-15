package com.hospital.util;

import java.util.regex.Pattern;

public final class ValidationUtil {

    private static final Pattern DNI_PATTERN = Pattern.compile("^\\d{8}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");
    private static final Pattern TELEFONO_PATTERN = Pattern.compile("^\\d{6,15}$");

    private ValidationUtil() {
    }

    public static boolean esVacio(String valor) {
        return valor == null || valor.isBlank();
    }

    public static boolean esDniValido(String dni) {
        return dni != null && DNI_PATTERN.matcher(dni).matches();
    }

    public static boolean esEmailValido(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean esTelefonoValido(String telefono) {
        return telefono != null && TELEFONO_PATTERN.matcher(telefono).matches();
    }
}
