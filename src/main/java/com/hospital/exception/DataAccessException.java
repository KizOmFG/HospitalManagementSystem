package com.hospital.exception;

import java.sql.SQLException;

/**
 * Unico punto donde una SQLException puede propagarse; todos los DAO la
 * capturan y la envuelven aqui para que las capas superiores no dependan
 * de java.sql.
 */
public class DataAccessException extends HospitalException {

    public DataAccessException(String contexto, SQLException causa) {
        super("Error de acceso a datos en: " + contexto, causa);
    }
}
