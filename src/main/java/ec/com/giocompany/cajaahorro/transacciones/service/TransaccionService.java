package ec.com.giocompany.cajaahorro.transacciones.service;

import ec.com.giocompany.cajaahorro.transacciones.model.pojo.DetalleTransaccionCajaAhorro;
import ec.com.giocompany.cajaahorro.transacciones.model.pojo.TransaccionCajaAhorro;
import ec.com.giocompany.cajaahorro.transacciones.model.request.CreateTransaccionRequest;

import java.sql.Timestamp;
import java.util.List;

public interface TransaccionService {
	

	
	TransaccionCajaAhorro createTransaccion(CreateTransaccionRequest request);
	List<TransaccionCajaAhorro> getTransaccionesCajaAhorro(String fechaTransaccionCajaAhorro, String numeroTransaccionCajaAhorro, String codigoCiclo);

	List<DetalleTransaccionCajaAhorro> getDetalleTransaccionesCajaAhorro(String secuencialTransaccionCajaAhorro, String codigoCajaAhorro);


}
