package edu.rutmiit.demo.restaurant_contract.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationRequest {
    @NotNull
    private Long customerId;

    @NotNull
    private Integer tableNumber;

    @Min(1)
    private Integer guestCount;

    @Future
    @NotNull
    private LocalDateTime reservationDate;

    @Min(30)
    private Integer duration;
}
