package ec.com.giocompany.cajaahorro.transacciones.model.pojo;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.sql.Timestamp;


@Entity
@Table(name = "gscatdettracajaho")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class DetalleTransaccionCajaAhorro {
    @EmbeddedId
    DetalleTransaccionCajaAhorroID id;
    @Column(name="SECTRACAJAHO")
    private String secuencialTransaccionCajaAhorro;
    @Column(name="CANTIDADAHORRO")
    private BigDecimal cantidadAhorro;
    @Column(name="CANTIDADFONDORESERVA")
    private BigDecimal cantidadFondoReserva;
    @Column(name="PAGOCREDITO")
    private BigDecimal pagoCredito;
    @Column(name="PAGOINTERES")
    private BigDecimal pagoInteres;
    @Column(name="PAGOACCIONES")
    private BigDecimal pagoAcciones;
    @Column(name="ASISTENCIA")
    private Boolean asistencia;
    @Column(name="CODIGOCICLO")
    private String codigoCiclo;
    @Column(name="SOLICITUDCREDITO")
    private Boolean solicitudCredito;
    @Column(name="TIENECREDITO")
    private Boolean tieneCredito;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name="SECTRACAJAHO", referencedColumnName="SECTRACAJAHO" ,insertable=false, updatable=false),
            @JoinColumn(name="CODIGOCAJAAHORRO", referencedColumnName="CODIGOCAJAAHORRO",insertable=false, updatable=false),
            @JoinColumn(name="CODIGOCICLO", referencedColumnName="CODIGOCICLO",insertable=false, updatable=false)
    })
    private TransaccionCajaAhorro transaccionCajaAhorro;


    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name="CODIGOCUENTA", referencedColumnName="CODIGOCUENTA" ,insertable=false, updatable=false),
            @JoinColumn(name="CEDULAIDENTIDAD", referencedColumnName="CEDULAIDENTIDAD",insertable=false, updatable=false)
    })

    private Cuenta cuenta;
    @Transient
    private Boolean editable;
    @Transient
    private Boolean pagoCutotacredito;
    @Transient
    private Boolean pagoAccion;

    @Column(name="USUARIOREGISTRO", nullable=false)
    private String usuarioRegistro;
    @Column(name="FECHAREGISTRO", nullable=false)
    private Timestamp fechaRegistro;
    @Column(name="USUARIOACTUALIZACION", nullable=true)
    private String usuarioModificacion;
    @Column(name="FECHAACTUALIZACION", nullable=true)
    private Timestamp fechaModificacion;



}
