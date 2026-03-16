package com.example.bookrezervation.controller;

import com.example.bookrezervation.dto.ReservationRequestDto;
import com.example.bookrezervation.dto.ReservationResponseDto;
import com.example.bookrezervation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ReservationResponseDto createReservation(
            @RequestBody ReservationRequestDto requestDto) {

        return reservationService.createReservation(requestDto);
    }

    @PutMapping("/{id}/approve")
    public ReservationResponseDto approveReservation(
            @PathVariable Long id) {

        return reservationService.approveReservation(id);
    }
}
