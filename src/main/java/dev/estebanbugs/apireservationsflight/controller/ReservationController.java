package dev.estebanbugs.apireservationsflight.controller;

import dev.estebanbugs.apireservationsflight.dto.ReservationDTO;
import dev.estebanbugs.apireservationsflight.exceptions.FlightException;
import dev.estebanbugs.apireservationsflight.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<ReservationDTO>> getReservations(){
        List<ReservationDTO> response = reservationService.getReservations();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationDTO> getReservationById(@PathVariable Long id){
        ReservationDTO response = reservationService.getReservationById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ReservationDTO> saveReservation(@RequestBody ReservationDTO reservationDTO){
        validateSaveReservation(reservationDTO);
        validateSave(reservationDTO);
        ReservationDTO response = reservationService.saveReservation(reservationDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservationDTO> updateReservation(@PathVariable Long id,@RequestBody ReservationDTO reservationDTO){
        validateUpdateReservation(reservationDTO);
        validateUpdate(reservationDTO);
        ReservationDTO response = reservationService.updateReservation(id, reservationDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ReservationDTO> deleteReservation(@PathVariable Long id){
        reservationService.deleteReservation(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    private  void validateSaveReservation(ReservationDTO reservationDTO){
        if(Objects.nonNull(reservationDTO.getId()) || Objects.isNull(reservationDTO.getItinerary()) || Objects.isNull(reservationDTO.getPassengers())){
            throw new FlightException("Something is not okay, please check the root nodes");
        }
    }

    private  void validateUpdateReservation(ReservationDTO reservationDTO){
        if(Objects.isNull(reservationDTO.getId()) || Objects.isNull(reservationDTO.getItinerary()) || Objects.isNull(reservationDTO.getPassengers())){
            throw new FlightException("Something is not okay, please check the root nodes");
        }
    }

    private void validateSave(ReservationDTO reservationDTO){
        if(Objects.nonNull(reservationDTO.getId()) ||
        Objects.isNull(reservationDTO.getItinerary())
        || Objects.isNull(reservationDTO.getPassengers())){
            throw new FlightException("Somethinh is not okay, please check the root nodes");
        }
    }

    private void validateUpdate(ReservationDTO reservationDTO){
        if(Objects.isNull(reservationDTO.getId()) ||
                Objects.isNull(reservationDTO.getItinerary())
                || Objects.isNull(reservationDTO.getPassengers())){
            throw new FlightException("Something is not okay, please check the root nodes");
        }
    }


}
