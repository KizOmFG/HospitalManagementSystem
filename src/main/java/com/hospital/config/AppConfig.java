package com.hospital.config;

import com.hospital.exception.HospitalException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Carga db.properties del classpath y expone getters tipados.
 * Falla rapido si el archivo no existe: preferible a un NullPointerException
 * tardio dentro de un DAO cuando se intente abrir la conexion.
 */
public final class AppConfig {

    private static final String CONFIG_FILE = "db.properties";
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream in = AppConfig.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (in == null) {
                throw new HospitalException("No se encontro '" + CONFIG_FILE + "' en el classpath. " +
                        "Copia db.properties.example a db.properties y completa tus credenciales de MySQL.");
            }
            PROPERTIES.load(in);
        } catch (IOException e) {
            throw new HospitalException("No se pudo leer '" + CONFIG_FILE + "'.", e);
        }
    }

    private AppConfig() {
    }

    public static String getDbHost() {
        return PROPERTIES.getProperty("db.host", "localhost");
    }

    public static String getDbPort() {
        return PROPERTIES.getProperty("db.port", "3306");
    }

    public static String getDbName() {
        return PROPERTIES.getProperty("db.name", "hospital_db");
    }

    public static String getDbUser() {
        return PROPERTIES.getProperty("db.user", "root");
    }

    public static String getDbPassword() {
        return PROPERTIES.getProperty("db.password", "");
    }

    public static boolean isUseSSL() {
        return Boolean.parseBoolean(PROPERTIES.getProperty("db.useSSL", "false"));
    }

    public static String getJdbcUrl() {
        return "jdbc:mysql://" + getDbHost() + ":" + getDbPort() + "/" + getDbName()
                + "?useSSL=" + isUseSSL() + "&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    }
}
