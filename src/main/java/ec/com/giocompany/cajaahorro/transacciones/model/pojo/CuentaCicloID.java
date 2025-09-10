package ec.com.giocompany.cajaahorro.transacciones.model.pojo;


import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;


@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class CuentaCicloID implements Serializable {


    @Column(name="CODIGOCUENTA")
    private String codigoCuenta;

    @Column(name="CODIGOCICLO")
    private String codigoCiclo;

    @Column(name="CEDULAIDENTIDAD")
    private String cedulaIdentidad;

    @Column(name="CODIGOCAJAAHORRO")
    private String codigoCajaAhorro;
}
