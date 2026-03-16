package com.example.bookrezervation.service;

import com.example.bookrezervation.dao.repository.BookRepository;
import com.example.bookrezervation.dao.repository.ReservationRepository;
import com.example.bookrezervation.dao.repository.UserRepository;
import com.example.bookrezervation.dto.ReservationRequestDto;
import com.example.bookrezervation.dto.ReservationResponseDto;
import com.example.bookrezervation.mapper.ReservationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final ReservationRepository reservationRepository;

    public ReservationResponseDto createReservation(ReservationRequestDto request) {

        var user = userRepository.findById(request.getUserId())
                .orElseThrow();

        var book = bookRepository.findById(request.getBookId())
                .orElseThrow();

        var reservation = ReservationMapper.mapToEntity(request);

        reservationRepository.save(reservation);

        return ReservationMapper.mapToResponse(reservation, book, user);
    }

    public ReservationResponseDto approveReservation(Long reservationId) {

        var reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        var user = userRepository.findById(reservation.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        var book = bookRepository.findById(reservation.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        reservation.setStatus("APPROVED");

        book.setStock(book.getStock() - 1);

        bookRepository.save(book);
        reservationRepository.save(reservation);

        return ReservationMapper.mapToResponse(reservation, book, user);
    }
}