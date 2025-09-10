package ec.com.giocompany.cajaahorro.socio.model.pojo;
import lombok.*;
import java.sql.Timestamp;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class SocioDto {
	private String cedulaIdentidad;
	private String direccion;
	private String estado;
	private String primerApellido;
	private String primerNombre;
	private String segundoApellido;
	private String segundoNombre;
	private String sexo;
	private String nombreCompleto;
	private String telefonoCelular;
	private String telefonoConvencional;
	private String codigoSocio;
	private String usuarioRegistro;
	private Timestamp fechaRegistro;
	private String usuarioModificacion;
	private Timestamp fechaModificacion;

}
