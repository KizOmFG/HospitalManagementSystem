package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.CitaRepository;
import com.hospital.interfaces.MedicoRepository;
import com.hospital.interfaces.PacienteRepository;
import com.hospital.model.Cita;
import com.hospital.model.EstadoCita;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CitaDAOImpl implements CitaRepository {

    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public CitaDAOImpl(PacienteRepository pacienteRepository, MedicoRepository medicoRepository) {
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    private Cita mapRow(ResultSet rs) throws SQLException {
        Cita cita = new Cita();
        cita.setIdCita(rs.getInt("id_cita"));
        cita.setPaciente(pacienteRepository.findById(rs.getInt("id_paciente")).orElse(null));
        cita.setMedico(medicoRepository.findById(rs.getInt("id_medico")).orElse(null));
        cita.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
        cita.setEstado(EstadoCita.valueOf(rs.getString("estado")));
        cita.setMotivo(rs.getString("motivo"));
        int idUsuarioRegistro = rs.getInt("id_usuario_registro");
        cita.setIdUsuarioRegistro(rs.wasNull() ? null : idUsuarioRegistro);
        Timestamp fc = rs.getTimestamp("fecha_creacion");
        cita.setFechaCreacion(fc == null ? null : fc.toLocalDateTime());
        return cita;
    }

    @Override
    public Cita save(Cita entidad) {
        String sql = "INSERT INTO citas (id_paciente, id_medico, fecha_hora, estado, motivo, id_usuario_registro) " +
                "VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setCommonParams(ps, entidad);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdCita(keys.getInt(1));
            }
            entidad.setFechaCreacion(LocalDateTime.now());
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("CitaDAOImpl.save", e);
        }
    }

    @Override
    public Cita update(Cita entidad) {
        String sql = "UPDATE citas SET id_paciente=?, id_medico=?, fecha_hora=?, estado=?, motivo=?, " +
                "id_usuario_registro=? WHERE id_cita=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            int idx = setCommonParams(ps, entidad);
            ps.setInt(idx, entidad.getIdCita());
            ps.executeUpdate();
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("CitaDAOImpl.update", e);
        }
    }

    private int setCommonParams(PreparedStatement ps, Cita entidad) throws SQLException {
        ps.setInt(1, entidad.getPaciente().getIdPaciente());
        ps.setInt(2, entidad.getMedico().getIdMedico());
        ps.setTimestamp(3, Timestamp.valueOf(entidad.getFechaHora()));
        ps.setString(4, entidad.getEstado().name());
        ps.setString(5, entidad.getMotivo());
        if (entidad.getIdUsuarioRegistro() == null) ps.setNull(6, Types.INTEGER);
        else ps.setInt(6, entidad.getIdUsuarioRegistro());
        return 7;
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM citas WHERE id_cita = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("CitaDAOImpl.deleteById", e);
        }
    }

    @Override
    public Optional<Cita> findById(Integer id) {
        String sql = "SELECT * FROM citas WHERE id_cita = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("CitaDAOImpl.findById", e);
        }
    }

    @Override
    public List<Cita> findByPaciente(Integer idPaciente) {
        String sql = "SELECT * FROM citas WHERE id_paciente = ? ORDER BY fecha_hora DESC";
        List<Cita> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, idPaciente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) result.add(mapRow(rs));
                return result;
            }
        } catch (SQLException e) {
            throw new DataAccessException("CitaDAOImpl.findByPaciente", e);
        }
    }

    @Override
    public List<Cita> findByMedico(Integer idMedico) {
        String sql = "SELECT * FROM citas WHERE id_medico = ? ORDER BY fecha_hora DESC";
        List<Cita> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, idMedico);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) result.add(mapRow(rs));
                return result;
            }
        } catch (SQLException e) {
            throw new DataAccessException("CitaDAOImpl.findByMedico", e);
        }
    }

    @Override
    public boolean existeConflictoHorario(Integer idMedico, LocalDateTime fechaHora) {
        String sql = "SELECT COUNT(*) FROM citas WHERE id_medico = ? AND fecha_hora = ? " +
                "AND estado <> 'CANCELADA'";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, idMedico);
            ps.setTimestamp(2, Timestamp.valueOf(fechaHora));
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new DataAccessException("CitaDAOImpl.existeConflictoHorario", e);
        }
    }

    @Override
    public List<Cita> findAll() {
        String sql = "SELECT * FROM citas ORDER BY fecha_hora DESC";
        List<Cita> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("CitaDAOImpl.findAll", e);
        }
    }
}
