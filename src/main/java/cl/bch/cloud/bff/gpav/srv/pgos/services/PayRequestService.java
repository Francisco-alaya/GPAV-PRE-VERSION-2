package cl.bch.cloud.bff.gpav.srv.pgos.services;

import cl.bch.cloud.bff.gpav.srv.pgos.dtos.MessageDTO;
import cl.bch.cloud.bff.gpav.srv.pgos.dtos.TransactionDTO;

public interface PayRequestService {

    /**
     * Returns a simple greeting text wrapped in a MessageDTO
     * @return {@link MessageDTO} A simple greeting message
     */
    MessageDTO payRequest(TransactionDTO transactionDTO);



}