package com.example.bookrezervation.mapper;

import com.example.bookrezervation.dao.entity.BookEntity;
import com.example.bookrezervation.dao.entity.ReservationEntity;
import com.example.bookrezervation.dao.entity.UserEntity;
import com.example.bookrezervation.dto.ReservationRequestDto;
import com.example.bookrezervation.dto.ReservationResponseDto;

import java.time.LocalDateTime;

public class ReservationMapper {

    public static ReservationEntity mapToEntity(ReservationRequestDto reservationRequestDto) {

        var reservation = new ReservationEntity();

        reservation.setUserId(reservationRequestDto.getUserId());
        reservation.setBookId(reservationRequestDto.getBookId());
        reservation.setStatus("PENDING");
        reservation.setCreatedAt(LocalDateTime.now());

        return reservation;
    }

    public static ReservationResponseDto mapToResponse(ReservationEntity reservationEntity,
                                                       BookEntity bookEntity,
                                                       UserEntity userEntity) {

        var response = new ReservationResponseDto();

        response.setId(reservationEntity.getId());
        response.setUserId(userEntity.getId());
        response.setUserName(userEntity.getName());
        response.setBookId(bookEntity.getId());
        response.setBookTitle(bookEntity.getTitle());
        response.setStatus(reservationEntity.getStatus());
        response.setCreatedAt(reservationEntity.getCreatedAt());

        return response;
    }
}
