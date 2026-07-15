package com.hospital.service;

import com.hospital.adapter.PaymentProcessor;
import com.hospital.adapter.PaymentProcessorFactory;
import com.hospital.adapter.ResultadoPago;
import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.PaymentProcessingException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.PagoRepository;
import com.hospital.interfaces.PagoService;
import com.hospital.model.EstadoPago;
import com.hospital.model.Pago;
import com.hospital.strategy.CalculadoraCosto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Orquesta el patron Strategy ({@link CalculadoraCosto}, segun el tipo de
 * seguro del paciente) y el patron Adapter ({@link PaymentProcessorFactory},
 * segun el metodo de pago elegido) para registrar un pago.
 */
public class PagoServiceImpl implements PagoService {

    private final PagoRepository pagoRepository;
    private final CalculadoraCosto calculadoraCosto;

    public PagoServiceImpl(PagoRepository pagoRepository, CalculadoraCosto calculadoraCosto) {
        this.pagoRepository = pagoRepository;
        this.calculadoraCosto = calculadoraCosto;
    }

    @Override
    public Pago registrarPago(Pago pagoSolicitado) {
        validar(pagoSolicitado);

        BigDecimal montoBase = pagoSolicitado.getMonto();
        BigDecimal costoFinal = calculadoraCosto.calcular(pagoSolicitado.getTipoSeguroAplicado(), montoBase);

        PaymentProcessor procesador = PaymentProcessorFactory.obtenerProcesador(pagoSolicitado.getMetodoPago());
        String referenciaCliente = "PAC-" + pagoSolicitado.getPaciente().getIdPaciente();
        ResultadoPago resultado = procesador.procesarPago(costoFinal, referenciaCliente);

        if (!resultado.exitoso()) {
            throw new PaymentProcessingException(pagoSolicitado.getMetodoPago(), resultado.mensaje());
        }

        pagoSolicitado.setMonto(costoFinal);
        pagoSolicitado.setEstado(EstadoPago.PAGADO);
        pagoSolicitado.setReferenciaTransaccion(resultado.referenciaTransaccion());
        return pagoRepository.save(pagoSolicitado);
    }

    @Override
    public Pago crear(Pago entidad) {
        return registrarPago(entidad);
    }

    @Override
    public Pago actualizar(Integer id, Pago entidad) {
        obtenerPorId(id);
        entidad.setIdPago(id);
        return pagoRepository.update(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        obtenerPorId(id);
        pagoRepository.deleteById(id);
    }

    @Override
    public Pago obtenerPorId(Integer id) {
        return pagoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pago", id));
    }

    @Override
    public List<Pago> listarTodos() {
        return new ArrayList<>(pagoRepository.findAll());
    }

    @Override
    public List<Pago> listarPorPaciente(Integer idPaciente) {
        return pagoRepository.findByPaciente(idPaciente);
    }

    private void validar(Pago entidad) {
        List<String> errores = new ArrayList<>();
        if (entidad.getPaciente() == null) errores.add("Debe seleccionar un paciente.");
        if (entidad.getMonto() == null || entidad.getMonto().compareTo(BigDecimal.ZERO) < 0) {
            errores.add("El monto base debe ser mayor o igual a cero.");
        }
        if (entidad.getMetodoPago() == null) errores.add("Debe seleccionar un metodo de pago.");
        if (entidad.getTipoSeguroAplicado() == null) errores.add("Debe indicar el tipo de seguro del paciente.");
        if (!errores.isEmpty()) throw new ValidationException(errores);
    }
}
