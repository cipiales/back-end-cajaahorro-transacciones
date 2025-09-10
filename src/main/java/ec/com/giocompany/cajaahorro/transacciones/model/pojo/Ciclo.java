package ec.com.giocompany.cajaahorro.transacciones.model.pojo;



import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "gscatciclo")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class Ciclo {


    @EmbeddedId
    private CicloID id = new CicloID(); // inicializado por defecto

    @Column(name="SECUENCIALACCION")
    private String secuencialAccion;
    @Column(name="ESCICLOACTUAL")
    private  Boolean esCicloActual;
    @Column(name="ESTADO")
    private String estado;
    @Column(name="FECHAFIN")
    private Timestamp fechaFin;
    @Column(name="FECHAINICIO")
    private Timestamp fechaInicio;





    @Column(name="TASAINTERESCREDITOS")
    private BigDecimal tasaInteresCreditos;

    @Column(name="CANTIDADAHORROFONDORESERVA")
    private BigDecimal cantidadAhorroFondoReserva;



    /*Auditoria*/
    @Column(name="USUARIOREGISTRO", nullable=false)
    private String usuarioRegistro;
    @Column(name="FECHAREGISTRO", nullable=false)
    private Timestamp fechaRegistro;
    @Column(name="USUARIOACTUALIZACION", nullable=true)
    private String usuarioModificacion;
    @Column(name="FECHAACTUALIZACION", nullable=true)
    private Timestamp fechaModificacion;
    /*Fin Auditoria*/


}
