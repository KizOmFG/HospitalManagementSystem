package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.MedicamentoRepository;
import com.hospital.model.Medicamento;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MedicamentoDAOImpl implements MedicamentoRepository {

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    private Medicamento mapRow(ResultSet rs) throws SQLException {
        Date fv = rs.getDate("fecha_vencimiento");
        return new Medicamento(
                rs.getInt("id_medicamento"),
                rs.getString("nombre"),
                rs.getString("descripcion"),
                rs.getInt("stock"),
                rs.getBigDecimal("precio_unitario"),
                fv == null ? null : fv.toLocalDate(),
                rs.getString("laboratorio"));
    }

    @Override
    public Medicamento save(Medicamento entidad) {
        String sql = "INSERT INTO medicamentos (nombre, descripcion, stock, precio_unitario, fecha_vencimiento, " +
                "laboratorio) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setCommonParams(ps, entidad);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdMedicamento(keys.getInt(1));
            }
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("MedicamentoDAOImpl.save", e);
        }
    }

    @Override
    public Medicamento update(Medicamento entidad) {
        String sql = "UPDATE medicamentos SET nombre=?, descripcion=?, stock=?, precio_unitario=?, " +
                "fecha_vencimiento=?, laboratorio=? WHERE id_medicamento=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            int idx = setCommonParams(ps, entidad);
            ps.setInt(idx, entidad.getIdMedicamento());
            ps.executeUpdate();
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("MedicamentoDAOImpl.update", e);
        }
    }

    private int setCommonParams(PreparedStatement ps, Medicamento entidad) throws SQLException {
        ps.setString(1, entidad.getNombre());
        ps.setString(2, entidad.getDescripcion());
        ps.setInt(3, entidad.getStock());
        ps.setBigDecimal(4, entidad.getPrecioUnitario());
        ps.setDate(5, entidad.getFechaVencimiento() == null ? null : Date.valueOf(entidad.getFechaVencimiento()));
        ps.setString(6, entidad.getLaboratorio());
        return 7;
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM medicamentos WHERE id_medicamento = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("MedicamentoDAOImpl.deleteById", e);
        }
    }

    @Override
    public Optional<Medicamento> findById(Integer id) {
        String sql = "SELECT * FROM medicamentos WHERE id_medicamento = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("MedicamentoDAOImpl.findById", e);
        }
    }

    @Override
    public List<Medicamento> findStockBajo() {
        String sql = "SELECT * FROM medicamentos WHERE stock < 10 ORDER BY stock";
        List<Medicamento> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("MedicamentoDAOImpl.findStockBajo", e);
        }
    }

    @Override
    public List<Medicamento> findAll() {
        String sql = "SELECT * FROM medicamentos ORDER BY nombre";
        List<Medicamento> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("MedicamentoDAOImpl.findAll", e);
        }
    }
}
