package ec.com.giocompany.cajaahorro.transacciones.model.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.util.Collection;

@Entity
@Table(name = "gscatcuenta")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class Cuenta {

	@Id
	@Column(name = "CODIGOCUENTA", nullable = false)
	private String codigoCuenta;



	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "CEDULAIDENTIDAD", referencedColumnName = "cedulaidentidad")
	private Socio socio;

	@Column(name="USUARIOREGISTRO", nullable=false)
	private String usuarioRegistro;
	@Column(name="FECHAREGISTRO", nullable=false)
	private Timestamp fechaRegistro;
	@Column(name="USUARIOACTUALIZACION", nullable=true)
	private String usuarioModificacion;
	@Column(name="FECHAACTUALIZACION", nullable=true)
	private Timestamp fechaModificacion;
	/*Fin Auditoria*/
	@Column(name="ESTADO", nullable=false)
	private String estado;
	@Column(name="CODIGOCAJAAHORRO", nullable=true)
	private String codigoCajaAhorro;
	/*@ManyToOne
	@JoinColumn(name = "CEDULAIDENTIDAD")*/


	@OneToMany(mappedBy="cuentaDTO" )
	private Collection<CuentaCiclo> cuentaCiclos;







	/*public void update(ec.com.giocompany.cajaahorro.administracion.model.pojo.CuentaDto cuentaDto) {
		//this.id = cuentaDto.;
		//this.socio.getCedulaIdentidad() = cuentaDto.getCodigoCuenta();
		this.codigoCuenta = cuentaDto.getCodigoCuenta();
		this.codigoCajaAhorro = cuentaDto.getCodigoCajaAhorro();
		this.estado = cuentaDto.getEstado();
		this.usuarioRegistro = cuentaDto.getUsuarioRegistro();
		this.usuarioModificacion = cuentaDto.getUsuarioModificacion();
		this.fechaRegistro = cuentaDto.getFechaRegistro();
		this.fechaModificacion = cuentaDto.getFechaModificacion();
		this.socio = cuentaDto.getSocio();
	}*/

}
