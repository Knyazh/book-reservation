package com.example.bookrezervation.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {

    private Long id;

    private Long userId;

    private String userName;

    private Long bookId;

    private String status;

    private String bookTitle;

    private LocalDateTime createdAt;
}