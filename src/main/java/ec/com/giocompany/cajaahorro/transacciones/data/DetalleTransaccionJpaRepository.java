package ec.com.giocompany.cajaahorro.transacciones.data;

import ec.com.giocompany.cajaahorro.transacciones.model.pojo.DetalleTransaccionCajaAhorro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

interface DetalleTransaccionJpaRepository extends JpaRepository<DetalleTransaccionCajaAhorro, Long>, JpaSpecificationExecutor<DetalleTransaccionCajaAhorro> {

    //Optional<DetalleTransaccionCajaAhorro> findByIdSecuencialTransaccionCajaAhorro(String secuenciaTransaccion);

	/*List<User> findByName(String name);

	List<User> findByCountry(String country);

	List<User> findByVisible(Boolean visible);

	List<User> findByNameAndCountry(String name, String country);*/

}
