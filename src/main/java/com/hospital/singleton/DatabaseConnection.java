package com.hospital.singleton;

import com.hospital.config.AppConfig;
import com.hospital.exception.HospitalException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Patron Singleton (Creacional).
 * <p>
 * Problema que resuelve: sin este patron, cada DAO podria abrir su propia
 * conexion JDBC, desperdiciando recursos y arriesgando configuraciones
 * inconsistentes (URL, usuario, timezone) entre capas.
 * <p>
 * Solucion: un unico punto de acceso ({@link #getInstance()}) que entrega
 * siempre la misma conexion administrada. Se implementa como enum de un solo
 * valor porque la JVM garantiza que el enum se instancia una unica vez de
 * forma segura entre hilos (thread-safe) sin necesidad de "double-checked
 * locking" manual.
 */
public enum DatabaseConnection {

    INSTANCE;

    private Connection connection;

    DatabaseConnection() {
        abrirConexion();
    }

    public static DatabaseConnection getInstance() {
        return INSTANCE;
    }

    public synchronized Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                abrirConexion();
            }
        } catch (SQLException e) {
            throw new HospitalException("No se pudo verificar el estado de la conexion a la base de datos.", e);
        }
        return connection;
    }

    private void abrirConexion() {
        try {
            connection = DriverManager.getConnection(
                    AppConfig.getJdbcUrl(), AppConfig.getDbUser(), AppConfig.getDbPassword());
        } catch (SQLException e) {
            throw new HospitalException(
                    "No se pudo conectar a MySQL en " + AppConfig.getJdbcUrl() +
                            ". Verifica que el servicio MySQL este activo y que db.properties tenga las credenciales correctas.",
                    e);
        }
    }

    public synchronized void cerrarConexion() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new HospitalException("No se pudo cerrar la conexion a la base de datos.", e);
        }
    }
}
