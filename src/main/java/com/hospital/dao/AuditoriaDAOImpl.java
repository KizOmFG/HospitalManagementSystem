package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.AuditoriaRepository;
import com.hospital.model.Auditoria;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuditoriaDAOImpl implements AuditoriaRepository {

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public Auditoria save(Auditoria entidad) {
        String sql = "INSERT INTO auditoria (id_usuario, accion, entidad_afectada, id_entidad, detalle, ip_origen) " +
                "VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            if (entidad.getIdUsuario() == null) ps.setNull(1, Types.INTEGER);
            else ps.setInt(1, entidad.getIdUsuario());
            ps.setString(2, entidad.getAccion());
            ps.setString(3, entidad.getEntidadAfectada());
            if (entidad.getIdEntidad() == null) ps.setNull(4, Types.INTEGER);
            else ps.setInt(4, entidad.getIdEntidad());
            ps.setString(5, entidad.getDetalle());
            ps.setString(6, entidad.getIpOrigen());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdAuditoria(keys.getInt(1));
            }
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("AuditoriaDAOImpl.save", e);
        }
    }

    @Override
    public List<Auditoria> findAll() {
        String sql = "SELECT * FROM auditoria ORDER BY fecha_hora DESC";
        List<Auditoria> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Auditoria a = new Auditoria();
                a.setIdAuditoria(rs.getInt("id_auditoria"));
                int idUsuario = rs.getInt("id_usuario");
                a.setIdUsuario(rs.wasNull() ? null : idUsuario);
                a.setAccion(rs.getString("accion"));
                a.setEntidadAfectada(rs.getString("entidad_afectada"));
                int idEntidad = rs.getInt("id_entidad");
                a.setIdEntidad(rs.wasNull() ? null : idEntidad);
                a.setDetalle(rs.getString("detalle"));
                a.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
                a.setIpOrigen(rs.getString("ip_origen"));
                result.add(a);
            }
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("AuditoriaDAOImpl.findAll", e);
        }
    }
}
