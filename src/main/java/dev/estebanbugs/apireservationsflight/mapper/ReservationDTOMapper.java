package dev.estebanbugs.apireservationsflight.mapper;

import dev.estebanbugs.apireservationsflight.dto.ReservationDTO;
import dev.estebanbugs.apireservationsflight.model.Reservation;
import org.springframework.core.convert.converter.Converter;

public interface ReservationDTOMapper extends Converter<ReservationDTO, Reservation> {

    Reservation convert(ReservationDTO source);
}
