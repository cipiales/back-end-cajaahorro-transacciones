package ec.com.giocompany.cajaahorro.transacciones.data;

import ec.com.giocompany.cajaahorro.transacciones.data.utils.SearchCriteria;
import ec.com.giocompany.cajaahorro.transacciones.data.utils.SearchOperation;
import ec.com.giocompany.cajaahorro.transacciones.data.utils.SearchStatement;
import ec.com.giocompany.cajaahorro.transacciones.model.pojo.TransaccionCajaAhorro;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.OffsetDateTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.text.ParseException;

@Repository
@RequiredArgsConstructor


@RestController

@Slf4j
public class TransaccionRepository {

    private final TransaccionJpaRepository repository;



    public TransaccionCajaAhorro save(TransaccionCajaAhorro transaccionCajaAhorro) {
        return repository.save(transaccionCajaAhorro);
    }

    public Optional<TransaccionCajaAhorro> findByIdSecuencialTransaccionCajaAhorro(String secuenciaTransaccion) {
        return  repository.findByIdSecuencialTransaccionCajaAhorro(secuenciaTransaccion);
    }

    public List<TransaccionCajaAhorro> getTransaccionesCajaAhorro(String fechaTransaccionCajaAhorro, String numeroTransaccionCajaAhorro, String codigoCiclo) throws ParseException {

log.info("fechaTransaccionCajaAhorro:"+fechaTransaccionCajaAhorro);
        log.info("numeroTransaccionCajaAhorro:"+numeroTransaccionCajaAhorro);
        log.info("codigoCiclo:"+codigoCiclo);
        SearchCriteria<TransaccionCajaAhorro> spec = new SearchCriteria<>();

        if (!fechaTransaccionCajaAhorro.trim().isEmpty()) {


            String pattern = "yyyy-MM-dd";



            spec.add(new SearchStatement("fechaTransaccionCajaAhorro", convertStringToTimestamp(fechaTransaccionCajaAhorro,pattern), SearchOperation.EQUAL));
        }
        if (!Objects.equals(numeroTransaccionCajaAhorro, "")) {
            spec.add(new SearchStatement("numeroTransaccionCajaAhorro", numeroTransaccionCajaAhorro, SearchOperation.EQUAL));
        }
        if (!Objects.equals(codigoCiclo, "")) {
            spec.add(new SearchStatement("cicloDTO.id.codigoCiclo", codigoCiclo, SearchOperation.EQUAL));
        }
        List<TransaccionCajaAhorro> resultados = repository.findAll(spec);
        return resultados;


    }

    /*private Timestamp convertStringToTimestamp(String dateString) throws ParseException {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null; // o manejar un valor por defecto
        }
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        return new Timestamp(df.parse(dateString).getTime());
    }*/

    public static Timestamp convertStringToTimestamp(String dateString, String pattern) throws ParseException {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null; // o manejar un valor por defecto
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        Date parsedDate = dateFormat.parse(dateString);
        return new Timestamp(parsedDate.getTime());
    }
}
