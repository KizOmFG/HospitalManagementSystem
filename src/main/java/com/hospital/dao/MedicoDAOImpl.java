package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.MedicoRepository;
import com.hospital.model.Especialidad;
import com.hospital.model.Medico;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MedicoDAOImpl implements MedicoRepository {

    private static final String SELECT_BASE =
            "SELECT m.*, e.nombre AS esp_nombre, e.descripcion AS esp_descripcion " +
                    "FROM medicos m JOIN especialidades e ON e.id_especialidad = m.id_especialidad";

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    private Medico mapRow(ResultSet rs) throws SQLException {
        Especialidad especialidad = new Especialidad(
                rs.getInt("id_especialidad"), rs.getString("esp_nombre"), rs.getString("esp_descripcion"));
        int idUsuario = rs.getInt("id_usuario");
        boolean idUsuarioNull = rs.wasNull();
        Time hIni = rs.getTime("horario_inicio");
        Time hFin = rs.getTime("horario_fin");
        return new Medico(
                rs.getInt("id_medico"),
                idUsuarioNull ? null : idUsuario,
                especialidad,
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("colegiatura"),
                rs.getString("telefono"),
                hIni == null ? null : hIni.toLocalTime(),
                hFin == null ? null : hFin.toLocalTime(),
                rs.getString("dias_atencion"),
                rs.getBoolean("activo"));
    }

    @Override
    public Medico save(Medico entidad) {
        String sql = "INSERT INTO medicos (id_usuario, id_especialidad, nombre, apellido, colegiatura, telefono, " +
                "horario_inicio, horario_fin, dias_atencion, activo) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setCommonParams(ps, entidad);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdMedico(keys.getInt(1));
            }
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("MedicoDAOImpl.save", e);
        }
    }

    @Override
    public Medico update(Medico entidad) {
        String sql = "UPDATE medicos SET id_usuario=?, id_especialidad=?, nombre=?, apellido=?, colegiatura=?, " +
                "telefono=?, horario_inicio=?, horario_fin=?, dias_atencion=?, activo=? WHERE id_medico=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            int idx = setCommonParams(ps, entidad);
            ps.setInt(idx, entidad.getIdMedico());
            ps.executeUpdate();
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("MedicoDAOImpl.update", e);
        }
    }

    private int setCommonParams(PreparedStatement ps, Medico entidad) throws SQLException {
        if (entidad.getIdUsuario() == null) ps.setNull(1, Types.INTEGER);
        else ps.setInt(1, entidad.getIdUsuario());
        ps.setInt(2, entidad.getEspecialidad().getIdEspecialidad());
        ps.setString(3, entidad.getNombre());
        ps.setString(4, entidad.getApellido());
        ps.setString(5, entidad.getColegiatura());
        ps.setString(6, entidad.getTelefono());
        ps.setTime(7, Time.valueOf(entidad.getHorarioInicio()));
        ps.setTime(8, Time.valueOf(entidad.getHorarioFin()));
        ps.setString(9, entidad.getDiasAtencion());
        ps.setBoolean(10, entidad.isActivo());
        return 11;
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM medicos WHERE id_medico = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("MedicoDAOImpl.deleteById", e);
        }
    }

    @Override
    public Optional<Medico> findById(Integer id) {
        String sql = SELECT_BASE + " WHERE m.id_medico = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("MedicoDAOImpl.findById", e);
        }
    }

    @Override
    public Optional<Medico> findByColegiatura(String colegiatura) {
        String sql = SELECT_BASE + " WHERE m.colegiatura = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, colegiatura);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("MedicoDAOImpl.findByColegiatura", e);
        }
    }

    @Override
    public List<Medico> findByEspecialidad(Integer idEspecialidad) {
        String sql = SELECT_BASE + " WHERE m.id_especialidad = ? ORDER BY m.apellido";
        List<Medico> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, idEspecialidad);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) result.add(mapRow(rs));
                return result;
            }
        } catch (SQLException e) {
            throw new DataAccessException("MedicoDAOImpl.findByEspecialidad", e);
        }
    }

    @Override
    public List<Medico> findAll() {
        String sql = SELECT_BASE + " ORDER BY m.apellido";
        List<Medico> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("MedicoDAOImpl.findAll", e);
        }
    }
}
