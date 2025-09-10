package ec.com.giocompany.cajaahorro.transacciones.model.pojo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.*;


@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class DetalleTransaccionCajaAhorroID {
	@Column(name="SECDETTRACAJAHO")
	private String secuencialDetalleTransacionCajaAhorro;
	@Column(name="CEDULAIDENTIDAD")
	private String cedulaIdentitidad;
	@Column(name="CODIGOCUENTA")
	private String codigoCuenta;
	@Column(name="CODIGOCAJAAHORRO")
	private String codigoCajaAhorro;

}
