package ec.com.giocompany.cajaahorro.transacciones.model.pojo;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "gscattracajaho")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class TransaccionCajaAhorro {



    @EmbeddedId
    private TransaccionCajaAhorroID id = new TransaccionCajaAhorroID(); // inicializado

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("cicloId") // cicloId es el nombre del atributo embebido en TransaccionCajaAhorroID
    @JoinColumns({
            @JoinColumn(name = "CODIGOCICLO", referencedColumnName = "CODIGOCICLO"),
            @JoinColumn(name = "CODIGOCAJAAHORRO", referencedColumnName = "CODIGOCAJAAHORRO")
    })
    private Ciclo cicloDTO;

    @Column(name="FECTRACAJAHO")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Timestamp fechaTransaccionCajaAhorro;
    @Column(name="TRAAHOTOT")
    private BigDecimal transaccionAhorroTotal;
    @Column(name="TRAFONRESTOT")
    private BigDecimal transaccionFondoReservaTotal;
    @Column(name="TRACRETOT")
    private BigDecimal transaccionCreditoTotal;
    @Column(name="PAGOINTERES")
    private BigDecimal pagoInteresTotal;
    @Column(name="PAGOACCIONES")
    private BigDecimal pagoAccionesTotal;
    @Column(name="ESTADO")
    private String estado;
    @Column(name="NUMTRACAJAHO")
    private Integer numeroTransaccionCajaAhorro;

    @Column(name="SALDOTOTALCAJAAHORRO")
    private BigDecimal saldoTotalCajaAhorro;

    @Column(name="SALTOTTRACAJAHO")
    private BigDecimal saldoTotalTransaccionCajaAhorro;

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
