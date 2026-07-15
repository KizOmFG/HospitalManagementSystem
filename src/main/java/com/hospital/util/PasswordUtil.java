package com.hospital.util;

import com.hospital.exception.HospitalException;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/**
 * Hashing simple con SHA-256. Suficiente para el alcance academico de este
 * proyecto; en un sistema en produccion se recomendaria bcrypt/Argon2 con
 * salt por usuario.
 */
public final class PasswordUtil {

    private PasswordUtil() {
    }

    public static String hash(String passwordPlano) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(passwordPlano.getBytes());
            return HexFormat.of().formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new HospitalException("Algoritmo de hashing no disponible.", e);
        }
    }

    public static boolean verifica(String passwordPlano, String hashAlmacenado) {
        return hash(passwordPlano).equals(hashAlmacenado);
    }
}
