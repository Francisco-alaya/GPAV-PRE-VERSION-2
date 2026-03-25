package cl.bch.cloud.bff.gpav.srv.pgos.controllers;

import cl.bch.cloud.bff.gpav.srv.pgos.dtos.MessageDTO;
import cl.bch.cloud.bff.gpav.srv.pgos.dtos.TransactionDTO;
import cl.bch.cloud.bff.gpav.srv.pgos.services.PayRequestService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.micrometer.observation.annotation.Observed;
import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;

@Observed
@RestController
@RequestMapping(path = "/gpav/payflow", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class PayRequestController {

    private static final Logger logger = LoggerFactory.getLogger(PayRequestController.class);
    private static final Logger stdLogger = LoggerFactory.getLogger("std.logger");

    private final PayRequestService payRequestService;

    /**
     * Procesa una solicitud de pago MT enviando los datos de la transacción
     * hacia el servicio PayRequestService.
     *
     * @param transactionDTO Información de la transacción a procesar
     * @return {@link MessageDTO} Respuesta con el resultado del procesamiento del pago
     */
    @Operation(
            summary = "Procesa una solicitud de pago",
            description = "Recibe los datos de la transacción y ejecuta el flujo de pago correspondiente.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Transacción procesada exitosamente",
                            content = @Content(schema = @Schema(implementation = MessageDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Parámetros inválidos o malformados",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class))
                    ),
                    @ApiResponse(
                            responseCode = "401",
                            description = "No autorizado",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class))
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Error interno durante el procesamiento de la transacción",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class))
                    )
            }
    )
    @PostMapping("/payment")
    public MessageDTO payRequest(@RequestBody TransactionDTO transactionDTO) {
        logger.info("payment - init");
        stdLogger.info("payment - solicitud recibida");

        MessageDTO controllerResponse = payRequestService.payRequest(transactionDTO);

        logger.info("payment - end");
        return controllerResponse;
    }
}