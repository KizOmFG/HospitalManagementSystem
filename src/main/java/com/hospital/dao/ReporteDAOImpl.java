package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.ReporteRepository;
import com.hospital.model.IngresoMensual;
import com.hospital.model.MetodoPago;
import com.hospital.singleton.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReporteDAOImpl implements ReporteRepository {

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public List<IngresoMensual> findIngresosPorMes() {
        String sql = "SELECT anio, mes, metodo_pago, total_ingresos, cantidad_pagos FROM vw_ingresos_por_mes " +
                "ORDER BY anio DESC, mes DESC, metodo_pago";
        List<IngresoMensual> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(new IngresoMensual(
                        rs.getInt("anio"),
                        rs.getInt("mes"),
                        MetodoPago.valueOf(rs.getString("metodo_pago")),
                        rs.getBigDecimal("total_ingresos"),
                        rs.getInt("cantidad_pagos")));
            }
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("ReporteDAOImpl.findIngresosPorMes", e);
        }
    }
}
