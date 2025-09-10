package ec.com.giocompany.cajaahorro.transacciones.facade;

import ec.com.giocompany.cajaahorro.transacciones.model.pojo.Cuenta;
import ec.com.giocompany.cajaahorro.transacciones.model.pojo.Secuencia;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CuentaFacade {

    @Value("${getCuenta.url}")
    private String getCuentaUrl;

    private final RestTemplate restTemplate;



    public List<Cuenta> getCuentas(String codigoCuenta, String cedulaIdentidad, String estado,String codigoCajaAhorro) {
        try {
            // Construir URL con query params
            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(getCuentaUrl)
                    .queryParam("codigoCuenta", codigoCuenta)
                    .queryParam("cedulaIdentidad", cedulaIdentidad)
                    .queryParam("estado", estado)
                    .queryParam("codigoCajaAhorro", codigoCajaAhorro);

            log.info("Enviando solicitud GET a {}", builder.toUriString());

            ResponseEntity<Cuenta[]> response = restTemplate.getForEntity(builder.toUriString(), Cuenta[].class);

            if (response.getBody() != null) {
                return Arrays.asList(response.getBody());
            } else {
                return Collections.emptyList();
            }

        } catch (HttpClientErrorException | HttpServerErrorException e) {
            log.error("Error HTTP: {}, params: {}, {}, {}", e.getStatusCode(), codigoCuenta, cedulaIdentidad, estado);
            return null;
        } catch (Exception e) {
            log.error("Error inesperado: {}, params: {}, {}, {}", e.getMessage(), codigoCuenta, cedulaIdentidad, estado);
            return null;
        }
    }

}
