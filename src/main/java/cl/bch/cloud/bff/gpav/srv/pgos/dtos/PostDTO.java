package cl.bch.cloud.bff.gpav.srv.pgos.dtos;

import io.soabase.recordbuilder.core.RecordBuilder;

@RecordBuilder
public record PostDTO(Integer userId,
        Integer id,
        String title,
        String body) implements PostDTOBuilder.With {
}