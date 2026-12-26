package dev.estebanbugs.apireservationsflight.mapper;

import dev.estebanbugs.apireservationsflight.dto.ReservationDTO;
import dev.estebanbugs.apireservationsflight.model.Reservation;
import org.mapstruct.Mapper;
import org.springframework.core.convert.converter.Converter;

@Mapper(componentModel = "spring")
public interface ReservationMapper extends Converter<Reservation, ReservationDTO> {

    @Override
    ReservationDTO convert(Reservation source);
}
