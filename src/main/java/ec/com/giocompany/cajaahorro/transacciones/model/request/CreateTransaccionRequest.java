package ec.com.giocompany.cajaahorro.transacciones.model.request;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateTransaccionRequest {
    private String secuencialTransaccionCajaAhorro;
    private String codigoCiclo;
    private String codigoCajaAhorro;
    private Timestamp fechaTransaccionCajaAhorro;
    private BigDecimal transaccionAhorroTotal;
    private BigDecimal transaccionFondoReservaTotal;
    private BigDecimal transaccionCreditoTotal;
    private BigDecimal pagoInteresTotal;
    private BigDecimal pagoAccionesTotal;
    private String estado;
    private Integer numeroTransaccionCajaAhorro;
    private BigDecimal saldoTotalCajaAhorro;
    private BigDecimal saldoTotalTransaccionCajaAhorro;
    private String usuarioRegistro;
    private Timestamp fechaRegistro;


}
