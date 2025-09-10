package ec.com.giocompany.cajaahorro.transacciones.data;

import ec.com.giocompany.cajaahorro.transacciones.data.utils.SearchCriteria;
import ec.com.giocompany.cajaahorro.transacciones.data.utils.SearchOperation;
import ec.com.giocompany.cajaahorro.transacciones.data.utils.SearchStatement;
import ec.com.giocompany.cajaahorro.transacciones.model.pojo.DetalleTransaccionCajaAhorro;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
@RequiredArgsConstructor


@RestController

@Slf4j
public class DetalleTransaccionRepository {

    private final DetalleTransaccionJpaRepository repository;



    public DetalleTransaccionCajaAhorro save(DetalleTransaccionCajaAhorro detalleTransaccionCajaAhorro) {
        return repository.save(detalleTransaccionCajaAhorro);
    }



    public List<DetalleTransaccionCajaAhorro> getDetalleTransaccionesCajaAhorro(String secuencialTransaccionCajaAhorro, String codigoCajaAhorro) throws ParseException {


        SearchCriteria<DetalleTransaccionCajaAhorro> spec = new SearchCriteria<>();


        if (!Objects.equals(secuencialTransaccionCajaAhorro, "")) {
            spec.add(new SearchStatement("secuencialTransaccionCajaAhorro", secuencialTransaccionCajaAhorro, SearchOperation.EQUAL));
        }
        if (!Objects.equals(codigoCajaAhorro, "")) {
            spec.add(new SearchStatement("codigoCajaAhorro", codigoCajaAhorro, SearchOperation.EQUAL));
        }
        List<DetalleTransaccionCajaAhorro> resultados = repository.findAll(spec);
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
