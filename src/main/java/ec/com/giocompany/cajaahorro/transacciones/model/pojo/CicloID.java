package ec.com.giocompany.cajaahorro.transacciones.model.pojo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;


@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode


public class CicloID {
    @Column(name="CODIGOCICLO")
    private String codigoCiclo;
    @Column(name="CODIGOCAJAAHORRO")
    private String codigoCajaAhorro;

    public CicloID(String codigoCiclo) {
        this.codigoCiclo = codigoCiclo;
    }
}
