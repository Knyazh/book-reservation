package com.example.bookrezervation.scheduler;

import com.example.bookrezervation.dao.entity.ReservationEntity;
import com.example.bookrezervation.dao.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ReservationScheduler {

    private final ReservationRepository reservationRepository;


    @Scheduled(fixedRate = 60000)
    public void deleteExpiredReservations() {

        List<ReservationEntity> pendingReservations =
                reservationRepository.findByStatus("PENDING");

        for (ReservationEntity res : pendingReservations) {


            if (res.getCreatedAt().plusHours(2).isBefore(LocalDateTime.now())) {
                reservationRepository.delete(res);
                System.out.println("Deleted expired reservation id: " + res.getId());
            }
        }
    }
}
