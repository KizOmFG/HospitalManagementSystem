package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.PacienteRepository;
import com.hospital.model.Paciente;
import com.hospital.model.TipoSeguro;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PacienteDAOImpl implements PacienteRepository {

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    private Paciente mapRow(ResultSet rs) throws SQLException {
        int idUsuario = rs.getInt("id_usuario");
        boolean idUsuarioNull = rs.wasNull();
        Date fn = rs.getDate("fecha_nacimiento");
        return new Paciente(
                rs.getInt("id_paciente"),
                idUsuarioNull ? null : idUsuario,
                rs.getString("dni"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                fn == null ? null : fn.toLocalDate(),
                rs.getString("telefono"),
                rs.getString("direccion"),
                rs.getString("email"),
                TipoSeguro.valueOf(rs.getString("tipo_seguro")),
                rs.getBoolean("activo"));
    }

    @Override
    public Paciente save(Paciente entidad) {
        String sql = "INSERT INTO pacientes (id_usuario, dni, nombre, apellido, fecha_nacimiento, telefono, " +
                "direccion, email, tipo_seguro, activo) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setCommonParams(ps, entidad);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdPaciente(keys.getInt(1));
            }
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("PacienteDAOImpl.save", e);
        }
    }

    @Override
    public Paciente update(Paciente entidad) {
        String sql = "UPDATE pacientes SET id_usuario=?, dni=?, nombre=?, apellido=?, fecha_nacimiento=?, " +
                "telefono=?, direccion=?, email=?, tipo_seguro=?, activo=? WHERE id_paciente=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            int idx = setCommonParams(ps, entidad);
            ps.setInt(idx, entidad.getIdPaciente());
            ps.executeUpdate();
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("PacienteDAOImpl.update", e);
        }
    }

    private int setCommonParams(PreparedStatement ps, Paciente entidad) throws SQLException {
        if (entidad.getIdUsuario() == null) ps.setNull(1, Types.INTEGER);
        else ps.setInt(1, entidad.getIdUsuario());
        ps.setString(2, entidad.getDni());
        ps.setString(3, entidad.getNombre());
        ps.setString(4, entidad.getApellido());
        ps.setDate(5, entidad.getFechaNacimiento() == null ? null : Date.valueOf(entidad.getFechaNacimiento()));
        ps.setString(6, entidad.getTelefono());
        ps.setString(7, entidad.getDireccion());
        ps.setString(8, entidad.getEmail());
        ps.setString(9, entidad.getTipoSeguro().name());
        ps.setBoolean(10, entidad.isActivo());
        return 11;
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM pacientes WHERE id_paciente = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("PacienteDAOImpl.deleteById", e);
        }
    }

    @Override
    public Optional<Paciente> findById(Integer id) {
        String sql = "SELECT * FROM pacientes WHERE id_paciente = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("PacienteDAOImpl.findById", e);
        }
    }

    @Override
    public Optional<Paciente> findByDni(String dni) {
        String sql = "SELECT * FROM pacientes WHERE dni = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("PacienteDAOImpl.findByDni", e);
        }
    }

    @Override
    public List<Paciente> findAll() {
        String sql = "SELECT * FROM pacientes ORDER BY apellido";
        List<Paciente> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("PacienteDAOImpl.findAll", e);
        }
    }
}
