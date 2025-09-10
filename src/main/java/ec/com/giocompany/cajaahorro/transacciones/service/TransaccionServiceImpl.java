package ec.com.giocompany.cajaahorro.transacciones.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.com.giocompany.cajaahorro.transacciones.data.DetalleTransaccionRepository;
import ec.com.giocompany.cajaahorro.transacciones.data.TransaccionRepository;
import ec.com.giocompany.cajaahorro.transacciones.facade.CuentaFacade;
import ec.com.giocompany.cajaahorro.transacciones.facade.SecuenciaFacade;
import ec.com.giocompany.cajaahorro.transacciones.model.pojo.*;
import ec.com.giocompany.cajaahorro.transacciones.model.request.CreateTransaccionRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;
import java.util.Optional;

import static ch.qos.logback.core.joran.spi.ConsoleTarget.SystemOut;
import static org.hibernate.internal.util.collections.CollectionHelper.isNotEmpty;

@Service
@Slf4j
public class TransaccionServiceImpl implements TransaccionService {

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private TransaccionRepository transaccionRepository;
	@Autowired
	private DetalleTransaccionRepository detalleTransaccionRepository;
	@Autowired
	private SecuenciaFacade secuenciaFacade;
	@Autowired
	private CuentaFacade cuentaFacade;

	@Override
	public TransaccionCajaAhorro createTransaccion(CreateTransaccionRequest request) {

		Optional<TransaccionCajaAhorro> transaccionOptional = transaccionRepository.findByIdSecuencialTransaccionCajaAhorro(request.getSecuencialTransaccionCajaAhorro());

		TransaccionCajaAhorro transaccion;
		if (transaccionOptional.isPresent()) {
			transaccion = transaccionOptional.get();
		} else {
			Secuencia secuencia = secuenciaFacade.getSecuencia("SECUENCIA_TRANSAC");

			CicloID cicloId = new CicloID();
			cicloId.setCodigoCiclo(request.getCodigoCiclo());
			cicloId.setCodigoCajaAhorro(request.getCodigoCajaAhorro());

			TransaccionCajaAhorroID transId = new TransaccionCajaAhorroID();
			transId.setSecuencialTransaccionCajaAhorro(secuencia.getValorSecuencia());
			transId.setId(cicloId);

			transaccion = TransaccionCajaAhorro.builder()

					.transaccionAhorroTotal(request.getTransaccionAhorroTotal())
					.fechaTransaccionCajaAhorro(request.getFechaTransaccionCajaAhorro())
					.transaccionFondoReservaTotal(request.getTransaccionFondoReservaTotal())
					.transaccionCreditoTotal(request.getTransaccionCreditoTotal())
					.pagoInteresTotal(request.getPagoInteresTotal())
					.pagoAccionesTotal(request.getPagoAccionesTotal())
					.estado(request.getEstado())
					.numeroTransaccionCajaAhorro(request.getNumeroTransaccionCajaAhorro())
					.estado(request.getEstado())
					.saldoTotalCajaAhorro(request.getSaldoTotalCajaAhorro())
					.saldoTotalTransaccionCajaAhorro(request.getSaldoTotalTransaccionCajaAhorro())
					.usuarioRegistro(request.getUsuarioRegistro())
					.fechaRegistro(request.getFechaRegistro())
					.id(transId)
					.build();
			transaccion = transaccionRepository.save(transaccion);

			//Obtener las cuentas
			Cuenta plantilla = new Cuenta();


			plantilla.setEstado("ACT");
			plantilla.setCodigoCajaAhorro(transaccion.getId().getId().getCodigoCajaAhorro());



			List<Cuenta> listaCuentasCajaAhorro = cuentaFacade.getCuentas(null,null,"ACT",request.getCodigoCajaAhorro());

			log.info("Cuentas:"+listaCuentasCajaAhorro.size());


			if (!listaCuentasCajaAhorro.isEmpty()) {



				for (Cuenta cuenta: listaCuentasCajaAhorro) {
					DetalleTransaccionCajaAhorro  detalleTransaccionCajaAhorroDTONuevo = new DetalleTransaccionCajaAhorro();

					log.info("Cuentas:"+cuenta.getCodigoCuenta());

					/*if (verificarCuentaCredito(cuentaDTO.getId().getCodigoCuenta(), listaCreditos)) {
						detalleTransaccionCajaAhorroDTONuevo.setTieneCredito(Boolean.TRUE);
					} else {
						detalleTransaccionCajaAhorroDTONuevo.setTieneCredito(Boolean.FALSE);
					}*/
					if (detalleTransaccionCajaAhorroDTONuevo.getId() == null) {
						detalleTransaccionCajaAhorroDTONuevo.setId(new DetalleTransaccionCajaAhorroID());
					}

					detalleTransaccionCajaAhorroDTONuevo.getId().setCedulaIdentitidad(cuenta.getSocio().getCedulaIdentidad());
					detalleTransaccionCajaAhorroDTONuevo.getId().setCodigoCuenta(cuenta.getCodigoCuenta());
					detalleTransaccionCajaAhorroDTONuevo.getId().setCodigoCajaAhorro(cuenta.getCodigoCajaAhorro());
					detalleTransaccionCajaAhorroDTONuevo.setCodigoCiclo(transaccion.getId().getId().getCodigoCiclo());
					detalleTransaccionCajaAhorroDTONuevo.setSecuencialTransaccionCajaAhorro(transaccion.getId().getSecuencialTransaccionCajaAhorro());
					detalleTransaccionCajaAhorroDTONuevo.setUsuarioRegistro(transaccion.getUsuarioRegistro());
					detalleTransaccionCajaAhorroDTONuevo.setFechaRegistro(transaccion.getFechaRegistro());

					Secuencia secuenciaDetalle = secuenciaFacade.getSecuencia("SECUENCIA_TRAN-DET");

					detalleTransaccionCajaAhorroDTONuevo.getId().setSecuencialDetalleTransacionCajaAhorro(secuenciaDetalle.getValorSecuencia());

					this.detalleTransaccionRepository.save(detalleTransaccionCajaAhorroDTONuevo);

					//registrarDetalleTransaccionCajaAhorro(detalleTransaccionCajaAhorroDTONuevo,null,null);


				}

			} else {
				log.info("No existen cuentas");
			}







		}
		return  transaccion;

	}

	@Override
	public List<TransaccionCajaAhorro> getTransaccionesCajaAhorro(String fechaTransaccionCajaAhorro, String numeroTransaccionCajaAhorro, String codigoCiclo) {
        try {
            return transaccionRepository.getTransaccionesCajaAhorro(fechaTransaccionCajaAhorro,numeroTransaccionCajaAhorro,codigoCiclo);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

	@Override
	public List<DetalleTransaccionCajaAhorro> getDetalleTransaccionesCajaAhorro(String secuencialTransaccionCajaAhorro, String codigoCajaAhorro) {
		try {
			return detalleTransaccionRepository.getDetalleTransaccionesCajaAhorro(secuencialTransaccionCajaAhorro,codigoCajaAhorro);
		} catch (ParseException e) {
			throw new RuntimeException(e);
		}
	}




}
