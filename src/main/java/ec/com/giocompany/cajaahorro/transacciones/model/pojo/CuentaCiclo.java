package ec.com.giocompany.cajaahorro.transacciones.model.pojo;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "gscatcuecic")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class CuentaCiclo {


    @EmbeddedId
    private CicloID id = new CicloID(); // inicializado por defecto

    @Column(name="NUMEROACCIONES")
    private Integer numeroAcciones;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name="CODIGOCUENTA", referencedColumnName="CODIGOCUENTA" ,insertable=false, updatable=false),
            @JoinColumn(name="CEDULAIDENTIDAD", referencedColumnName="CEDULAIDENTIDAD",insertable=false, updatable=false)

    })
    private Cuenta cuentaDTO;




}
