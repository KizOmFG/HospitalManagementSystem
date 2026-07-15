package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.CitaRepository;
import com.hospital.interfaces.HistoriaClinicaRepository;
import com.hospital.model.HistoriaClinica;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HistoriaClinicaDAOImpl implements HistoriaClinicaRepository {

    private final CitaRepository citaRepository;

    public HistoriaClinicaDAOImpl(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    private HistoriaClinica mapRow(ResultSet rs) throws SQLException {
        HistoriaClinica h = new HistoriaClinica();
        h.setIdHistoria(rs.getInt("id_historia"));
        h.setCita(citaRepository.findById(rs.getInt("id_cita")).orElse(null));
        h.setDiagnostico(rs.getString("diagnostico"));
        h.setTratamiento(rs.getString("tratamiento"));
        h.setObservaciones(rs.getString("observaciones"));
        Timestamp fr = rs.getTimestamp("fecha_registro");
        h.setFechaRegistro(fr == null ? null : fr.toLocalDateTime());
        return h;
    }

    @Override
    public HistoriaClinica save(HistoriaClinica entidad) {
        String sql = "INSERT INTO historias_clinicas (id_cita, diagnostico, tratamiento, observaciones) " +
                "VALUES (?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, entidad.getCita().getIdCita());
            ps.setString(2, entidad.getDiagnostico());
            ps.setString(3, entidad.getTratamiento());
            ps.setString(4, entidad.getObservaciones());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdHistoria(keys.getInt(1));
            }
            entidad.setFechaRegistro(LocalDateTime.now());
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("HistoriaClinicaDAOImpl.save", e);
        }
    }

    @Override
    public HistoriaClinica update(HistoriaClinica entidad) {
        String sql = "UPDATE historias_clinicas SET diagnostico=?, tratamiento=?, observaciones=? WHERE id_historia=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, entidad.getDiagnostico());
            ps.setString(2, entidad.getTratamiento());
            ps.setString(3, entidad.getObservaciones());
            ps.setInt(4, entidad.getIdHistoria());
            ps.executeUpdate();
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("HistoriaClinicaDAOImpl.update", e);
        }
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM historias_clinicas WHERE id_historia = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("HistoriaClinicaDAOImpl.deleteById", e);
        }
    }

    @Override
    public Optional<HistoriaClinica> findById(Integer id) {
        String sql = "SELECT * FROM historias_clinicas WHERE id_historia = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("HistoriaClinicaDAOImpl.findById", e);
        }
    }

    @Override
    public Optional<HistoriaClinica> findByCita(Integer idCita) {
        String sql = "SELECT * FROM historias_clinicas WHERE id_cita = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, idCita);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("HistoriaClinicaDAOImpl.findByCita", e);
        }
    }

    @Override
    public List<HistoriaClinica> findByPaciente(Integer idPaciente) {
        String sql = "SELECT h.* FROM historias_clinicas h JOIN citas c ON c.id_cita = h.id_cita " +
                "WHERE c.id_paciente = ? ORDER BY h.fecha_registro DESC";
        List<HistoriaClinica> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, idPaciente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) result.add(mapRow(rs));
                return result;
            }
        } catch (SQLException e) {
            throw new DataAccessException("HistoriaClinicaDAOImpl.findByPaciente", e);
        }
    }

    @Override
    public List<HistoriaClinica> findAll() {
        String sql = "SELECT * FROM historias_clinicas ORDER BY fecha_registro DESC";
        List<HistoriaClinica> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("HistoriaClinicaDAOImpl.findAll", e);
        }
    }
}
