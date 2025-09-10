package ec.com.giocompany.cajaahorro.transacciones.model.pojo;

import jakarta.persistence.*;
import lombok.*;


@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode


public class TransaccionCajaAhorroID {
	@Column(name="SECTRACAJAHO")
	private String secuencialTransaccionCajaAhorro;

	@Embedded
	//private CicloID id; // FK compuesta hacia Ciclo

	private CicloID id = new CicloID(); // inicializado


}
