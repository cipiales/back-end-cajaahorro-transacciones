package ec.com.giocompany.cajaahorro.transacciones.data;

import ec.com.giocompany.cajaahorro.transacciones.model.pojo.TransaccionCajaAhorro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

interface TransaccionJpaRepository extends JpaRepository<TransaccionCajaAhorro, Long>, JpaSpecificationExecutor<TransaccionCajaAhorro> {

    Optional<TransaccionCajaAhorro> findByIdSecuencialTransaccionCajaAhorro(String secuenciaTransaccion);

	/*List<User> findByName(String name);

	List<User> findByCountry(String country);

	List<User> findByVisible(Boolean visible);

	List<User> findByNameAndCountry(String name, String country);*/

}
