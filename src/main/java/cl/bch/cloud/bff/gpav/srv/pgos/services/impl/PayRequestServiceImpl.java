package cl.bch.cloud.bff.gpav.srv.pgos.services.impl;

import cl.bch.cloud.bff.gpav.srv.pgos.dtos.MessageDTO;

import cl.bch.cloud.bff.gpav.srv.pgos.dtos.TransactionDTO;
import cl.bch.cloud.bff.gpav.srv.pgos.dtos.TransactionResponseDTO;
import cl.bch.cloud.bff.gpav.srv.pgos.repositories.JsonPlaceHolderRepository;
import cl.bch.cloud.bff.gpav.srv.pgos.services.PayRequestService;
import io.micrometer.observation.annotation.Observed;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Observed
@Service
@RequiredArgsConstructor
public class PayRequestServiceImpl implements PayRequestService {

    private static final Logger logger = LoggerFactory.getLogger(PayRequestServiceImpl.class);

    @Value("OK")
    private String statusMessageOk;

    @Value("${properties.helloService.greetingMessage}")
    private String greetingMessage;

    private final JsonPlaceHolderRepository jsonPlaceHolderRepository;

    /**
     * Returns a simple greeting text wrapped in a MessageDTO
     * @return {@link MessageDTO} A simple greeting message
     */
    @Override
    public MessageDTO payRequest(TransactionDTO transactionDTO) {

        TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();

        transactionResponseDTO.setEstado("pendiente");
        return new MessageDTO.MessageDTOBuilder()
                .status("200")
                .message("servicio de solicitud de pago respodiendo!").
                body(transactionResponseDTO).build();
    }


}