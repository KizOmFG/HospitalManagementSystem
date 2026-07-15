package com.hospital.dao;

import com.hospital.exception.DataAccessException;
import com.hospital.interfaces.PacienteRepository;
import com.hospital.interfaces.PagoRepository;
import com.hospital.model.EstadoPago;
import com.hospital.model.MetodoPago;
import com.hospital.model.Pago;
import com.hospital.model.TipoSeguro;
import com.hospital.singleton.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PagoDAOImpl implements PagoRepository {

    private final PacienteRepository pacienteRepository;

    public PagoDAOImpl(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    private Pago mapRow(ResultSet rs) throws SQLException {
        Pago pago = new Pago();
        pago.setIdPago(rs.getInt("id_pago"));
        int idCita = rs.getInt("id_cita");
        pago.setIdCita(rs.wasNull() ? null : idCita);
        pago.setPaciente(pacienteRepository.findById(rs.getInt("id_paciente")).orElse(null));
        pago.setMonto(rs.getBigDecimal("monto"));
        pago.setMetodoPago(MetodoPago.valueOf(rs.getString("metodo_pago")));
        pago.setTipoSeguroAplicado(TipoSeguro.valueOf(rs.getString("tipo_seguro_aplicado")));
        pago.setEstado(EstadoPago.valueOf(rs.getString("estado")));
        pago.setReferenciaTransaccion(rs.getString("referencia_transaccion"));
        Timestamp fp = rs.getTimestamp("fecha_pago");
        pago.setFechaPago(fp == null ? null : fp.toLocalDateTime());
        return pago;
    }

    @Override
    public Pago save(Pago entidad) {
        String sql = "INSERT INTO pagos (id_cita, id_paciente, monto, metodo_pago, tipo_seguro_aplicado, estado, " +
                "referencia_transaccion) VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setCommonParams(ps, entidad);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) entidad.setIdPago(keys.getInt(1));
            }
            entidad.setFechaPago(LocalDateTime.now());
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("PagoDAOImpl.save", e);
        }
    }

    @Override
    public Pago update(Pago entidad) {
        String sql = "UPDATE pagos SET id_cita=?, id_paciente=?, monto=?, metodo_pago=?, tipo_seguro_aplicado=?, " +
                "estado=?, referencia_transaccion=? WHERE id_pago=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            int idx = setCommonParams(ps, entidad);
            ps.setInt(idx, entidad.getIdPago());
            ps.executeUpdate();
            return entidad;
        } catch (SQLException e) {
            throw new DataAccessException("PagoDAOImpl.update", e);
        }
    }

    private int setCommonParams(PreparedStatement ps, Pago entidad) throws SQLException {
        if (entidad.getIdCita() == null) ps.setNull(1, Types.INTEGER);
        else ps.setInt(1, entidad.getIdCita());
        ps.setInt(2, entidad.getPaciente().getIdPaciente());
        ps.setBigDecimal(3, entidad.getMonto());
        ps.setString(4, entidad.getMetodoPago().name());
        ps.setString(5, entidad.getTipoSeguroAplicado().name());
        ps.setString(6, entidad.getEstado().name());
        ps.setString(7, entidad.getReferenciaTransaccion());
        return 8;
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM pagos WHERE id_pago = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("PagoDAOImpl.deleteById", e);
        }
    }

    @Override
    public Optional<Pago> findById(Integer id) {
        String sql = "SELECT * FROM pagos WHERE id_pago = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("PagoDAOImpl.findById", e);
        }
    }

    @Override
    public List<Pago> findByPaciente(Integer idPaciente) {
        String sql = "SELECT * FROM pagos WHERE id_paciente = ? ORDER BY fecha_pago DESC";
        List<Pago> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, idPaciente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) result.add(mapRow(rs));
                return result;
            }
        } catch (SQLException e) {
            throw new DataAccessException("PagoDAOImpl.findByPaciente", e);
        }
    }

    @Override
    public List<Pago> findAll() {
        String sql = "SELECT * FROM pagos ORDER BY fecha_pago DESC";
        List<Pago> result = new ArrayList<>();
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(mapRow(rs));
            return result;
        } catch (SQLException e) {
            throw new DataAccessException("PagoDAOImpl.findAll", e);
        }
    }
}
