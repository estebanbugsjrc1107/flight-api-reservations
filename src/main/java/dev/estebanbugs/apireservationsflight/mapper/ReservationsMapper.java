package dev.estebanbugs.apireservationsflight.mapper;

import dev.estebanbugs.apireservationsflight.dto.ReservationDTO;
import dev.estebanbugs.apireservationsflight.model.Reservation;
import org.mapstruct.Mapper;
import org.springframework.core.convert.converter.Converter;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationsMapper extends Converter<List<Reservation>, List<ReservationDTO>> {

    @Override
    List<ReservationDTO> convert(List<Reservation> source);
}
