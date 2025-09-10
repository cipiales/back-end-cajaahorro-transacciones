package ec.com.giocompany.cajaahorro.transacciones.controller;



import ec.com.giocompany.cajaahorro.transacciones.model.pojo.DetalleTransaccionCajaAhorro;
import ec.com.giocompany.cajaahorro.transacciones.model.pojo.TransaccionCajaAhorro;

import ec.com.giocompany.cajaahorro.transacciones.model.request.CreateTransaccionRequest;
import ec.com.giocompany.cajaahorro.transacciones.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Cuentas Controller", description = "Microservicio encargado de exponer operaciones CRUD sobre transacciones alojados en una base de datos en memoria.")
public class TransaccionController {

    private final TransaccionService service;


    @PostMapping("/transaccion")
    @Operation(
            operationId = "Insertar un transaccion",
            description = "Operacion de escritura",
            summary = "Se crea un socio a partir de sus datos.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del producto a crear.",
                    required = true,
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CreateTransaccionRequest.class))))
    @ApiResponse(
            responseCode = "201",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TransaccionCajaAhorro.class)))
    @ApiResponse(
            responseCode = "400",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class)),
            description = "Datos incorrectos introducidos.")
    @ApiResponse(
            responseCode = "404",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class)),
            description = "No se ha encontrado el producto con el identificador indicado.")
    public ResponseEntity<TransaccionCajaAhorro> addTransaccion(@RequestBody CreateTransaccionRequest request) {

        TransaccionCajaAhorro createdTransaccion = service.createTransaccion(request);

        if (createdTransaccion != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(createdTransaccion);
        } else {
            return ResponseEntity.badRequest().build();
        }
    }


    @GetMapping("/transaccion")
    @Operation(
            operationId = "obtener transaccion",
            description = "Operacion de lectura",
            summary = "Se devuelve listado de transaccion  almacenado en la base de datos.")
    @ApiResponse(
            responseCode = "200",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TransaccionCajaAhorro.class)))

    public ResponseEntity<List<TransaccionCajaAhorro>> getTransaccionesCajaAhorro(
            @RequestHeader Map<String, String> headers,
            @Parameter(name = "fechaTransaccionCajaAhorro", description = "Fecha  Transaccion ", example = "2025-10-01", required = false)
            @RequestParam(required = false) String fechaTransaccionCajaAhorro,
            @Parameter(name = "numeroTransaccionCajaAhorro", description = "numeroSemana de la Transacciòn", example = "10", required = false)
            @RequestParam(required = false) String numeroTransaccionCajaAhorro,
            @Parameter(name = "codigoCiclo", description = "Ciclo de la transaccion", example = "1", required = false)
            @RequestParam(required = false) String codigoCiclo) {

        log.info("headers: {}", headers);
        log.info("fechaTransaccionCajaAhorro: ", fechaTransaccionCajaAhorro);
        log.info("numeroTransaccionCajaAhorro: ", numeroTransaccionCajaAhorro);
        log.info("codigoCiclo: ", codigoCiclo);
        List<TransaccionCajaAhorro> transaccionCajaAhorros = service.getTransaccionesCajaAhorro(fechaTransaccionCajaAhorro, numeroTransaccionCajaAhorro,codigoCiclo);

        log.info("Tamaño Coleccion:"+transaccionCajaAhorros.size());
        if (transaccionCajaAhorros != null) {
            return ResponseEntity.ok(transaccionCajaAhorros);
        } else {
            return ResponseEntity.ok(Collections.emptyList());
        }
    }


    @GetMapping("/detalletransaccion")
    @Operation(
            operationId = "obtener detalletransaccion",
            description = "Operacion de lectura",
            summary = "Se devuelve listado de detalletransaccion  almacenado en la base de datos.")
    @ApiResponse(
            responseCode = "200",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = DetalleTransaccionCajaAhorro.class)))

    public ResponseEntity<List<DetalleTransaccionCajaAhorro>> getDetalleTransaccionesCajaAhorro(
            @RequestHeader Map<String, String> headers,

            @Parameter(name = "secuencialTransaccionCajaAhorro", description = "secuencialTransaccionCajaAhorro de la Transacciòn", example = "10", required = false)
            @RequestParam(required = false) String secuencialTransaccionCajaAhorro,
            @Parameter(name = "codigoCajaAhorro", description = "codigoCajaAhorro de la transaccion", example = "1", required = false)
            @RequestParam(required = false) String codigoCajaAhorro) {

        log.info("headers: {}", headers);
        log.info("secuencialTransaccionCajaAhorro: ", secuencialTransaccionCajaAhorro);
        log.info("codigoCajaAhorro: ", codigoCajaAhorro);

        List<DetalleTransaccionCajaAhorro> detalleTransaccionCajaAhorros = service.getDetalleTransaccionesCajaAhorro(secuencialTransaccionCajaAhorro,codigoCajaAhorro);

        log.info("Tamaño Coleccion:"+detalleTransaccionCajaAhorros.size());
        if (detalleTransaccionCajaAhorros != null) {
            return ResponseEntity.ok(detalleTransaccionCajaAhorros);
        } else {
            return ResponseEntity.ok(Collections.emptyList());
        }
    }




}
