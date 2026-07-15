package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.EspecialidadRepository;
import com.hospital.model.Especialidad;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EspecialidadDAOImpl implements EspecialidadRepository {

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    private Especialidad mapRow(ResultSet rs) throws SQLException {
        return new Especialidad(rs.getInt("id_especialidad"), rs.getString("nombre"), rs.getString("descripcion"));
    }

    @Override
    public Especialidad save(Especialidad entidad) {
        String sql = "INSERT INTO especialidades (nombre, descripcion) VALUES (?, ?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getDescripcion());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdEspecialidad(keys.getInt(1));
            }
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("EspecialidadDAOImpl.save", e);
        }
    }

    @Override
    public Especialidad update(Especialidad entidad) {
        String sql = "UPDATE especialidades SET nombre=?, descripcion=? WHERE id_especialidad=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getDescripcion());
            ps.setInt(3, entidad.getIdEspecialidad());
            ps.executeUpdate();
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("EspecialidadDAOImpl.update", e);
        }
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM especialidades WHERE id_especialidad = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("EspecialidadDAOImpl.deleteById", e);
        }
    }

    @Override
    public Optional<Especialidad> findById(Integer id) {
        String sql = "SELECT * FROM especialidades WHERE id_especialidad = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("EspecialidadDAOImpl.findById", e);
        }
    }

    @Override
    public Optional<Especialidad> findByNombre(String nombre) {
        String sql = "SELECT * FROM especialidades WHERE nombre = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("EspecialidadDAOImpl.findByNombre", e);
        }
    }

    @Override
    public List<Especialidad> findAll() {
        String sql = "SELECT * FROM especialidades ORDER BY nombre";
        List<Especialidad> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("EspecialidadDAOImpl.findAll", e);
        }
    }
}
