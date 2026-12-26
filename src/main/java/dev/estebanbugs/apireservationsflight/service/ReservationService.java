package dev.estebanbugs.apireservationsflight.service;

import dev.estebanbugs.apireservationsflight.dto.ReservationDTO;
import dev.estebanbugs.apireservationsflight.exceptions.FlightException;
import dev.estebanbugs.apireservationsflight.model.Reservation;
import dev.estebanbugs.apireservationsflight.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ReservationService {

    private ReservationRepository repository;
    private ConversionService conversionService;

    @Autowired
    public ReservationService(ReservationRepository repository, ConversionService conversionService) {
        this.repository = repository;
        this.conversionService = conversionService;
    }

    public List<ReservationDTO> getReservations() {
        return conversionService.convert(repository.getReservations(),List.class);
    }

    public ReservationDTO getReservationById(Long id) {
        Optional<Reservation> result = repository.getReservationById(id);
        if(result.isEmpty()){
            throw new FlightException("No reservation found");
        }
        return conversionService.convert(result.get(),ReservationDTO.class);
    }

    public ReservationDTO saveReservation(ReservationDTO reservationDTO) {
        if(Objects.nonNull(reservationDTO.getId())){
            throw new FlightException("Reservation already exists");
        }
        Reservation transformed = conversionService.convert(reservationDTO, Reservation.class);
        Reservation result = repository.saveReservation(Objects.requireNonNull(transformed));
        return conversionService.convert(result, ReservationDTO.class);
    }

    public ReservationDTO updateReservation(Long id, ReservationDTO reservationDTO) {
        if(getReservationById(id)==null){
            throw new FlightException("Reservation not found");
        }
        Reservation transformed = conversionService.convert(reservationDTO, Reservation.class);
        Reservation result = repository.saveReservation(Objects.requireNonNull(transformed));
        return conversionService.convert(result, ReservationDTO.class);
    }

    public void deleteReservation(Long id) {
        if(getReservationById(id)==null){
            throw new FlightException("Reservation not found");
        }
        repository.deleteReservation(id);
    }

}
