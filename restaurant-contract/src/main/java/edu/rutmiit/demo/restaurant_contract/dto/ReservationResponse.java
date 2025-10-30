package edu.rutmiit.demo.restaurant_contract.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Relation(collectionRelation = "reservations", itemRelation = "reservation")
public class ReservationResponse extends RepresentationModel<ReservationResponse> {
    private Long id;
    private String reservationNumber;
    private Long customerId;
    private Integer tableNumber;
    private Integer guestCount;
    private LocalDateTime reservationDate;
    private Integer duration;
    private String status;
}
