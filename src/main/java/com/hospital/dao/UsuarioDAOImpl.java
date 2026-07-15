package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.UsuarioRepository;
import com.hospital.model.RolTipo;
import com.hospital.model.Usuario;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioDAOImpl implements UsuarioRepository {

    private static final String SELECT_BASE =
            "SELECT u.*, r.nombre_rol FROM usuarios u JOIN roles r ON r.id_rol = u.id_rol";

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    private Usuario mapRow(ResultSet rs) throws SQLException {
        Timestamp fc = rs.getTimestamp("fecha_creacion");
        return new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("email"),
                rs.getString("username"),
                rs.getString("password_hash"),
                RolTipo.valueOf(rs.getString("nombre_rol")),
                rs.getBoolean("activo"),
                fc == null ? null : fc.toLocalDateTime());
    }

    private int resolveIdRol(RolTipo rol) throws SQLException {
        String sql = "SELECT id_rol FROM roles WHERE nombre_rol = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, rol.name());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
                throw new SQLException("Rol no configurado en BD: " + rol);
            }
        }
    }

    @Override
    public Usuario save(Usuario entidad) {
        String sql = "INSERT INTO usuarios (nombre, apellido, email, username, password_hash, id_rol, activo) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getApellido());
            ps.setString(3, entidad.getEmail());
            ps.setString(4, entidad.getUsername());
            ps.setString(5, entidad.getPasswordHash());
            ps.setInt(6, resolveIdRol(entidad.getRol()));
            ps.setBoolean(7, entidad.isActivo());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdUsuario(keys.getInt(1));
            }
            entidad.setFechaCreacion(LocalDateTime.now());
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("UsuarioDAOImpl.save", e);
        }
    }

    @Override
    public Usuario update(Usuario entidad) {
        String sql = "UPDATE usuarios SET nombre=?, apellido=?, email=?, username=?, password_hash=?, id_rol=?, activo=? " +
                "WHERE id_usuario=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getApellido());
            ps.setString(3, entidad.getEmail());
            ps.setString(4, entidad.getUsername());
            ps.setString(5, entidad.getPasswordHash());
            ps.setInt(6, resolveIdRol(entidad.getRol()));
            ps.setBoolean(7, entidad.isActivo());
            ps.setInt(8, entidad.getIdUsuario());
            ps.executeUpdate();
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("UsuarioDAOImpl.update", e);
        }
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("UsuarioDAOImpl.deleteById", e);
        }
    }

    @Override
    public Optional<Usuario> findById(Integer id) {
        String sql = SELECT_BASE + " WHERE u.id_usuario = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("UsuarioDAOImpl.findById", e);
        }
    }

    @Override
    public Optional<Usuario> findByUsername(String username) {
        String sql = SELECT_BASE + " WHERE u.username = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("UsuarioDAOImpl.findByUsername", e);
        }
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        String sql = SELECT_BASE + " WHERE u.email = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("UsuarioDAOImpl.findByEmail", e);
        }
    }

    @Override
    public List<Usuario> findAll() {
        String sql = SELECT_BASE + " ORDER BY u.id_usuario";
        List<Usuario> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("UsuarioDAOImpl.findAll", e);
        }
    }
}
