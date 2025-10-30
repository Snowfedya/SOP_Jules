package edu.rutmiit.demo.restaurant_contract.endpoints;

import edu.rutmiit.demo.restaurant_contract.dto.PagedResponse;
import edu.rutmiit.demo.restaurant_contract.dto.ReservationRequest;
import edu.rutmiit.demo.restaurant_contract.dto.ReservationResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Бронирования", description = "API для управления бронированиями столиков")
@RequestMapping("/api/v1/reservations")
public interface ReservationApi {

    @Operation(summary = "Создать новое бронирование")
    @ApiResponse(responseCode = "201", description = "Бронирование создано")
    @ApiResponse(responseCode = "409", description = "Столик уже забронирован")
    @PostMapping
    ResponseEntity<ReservationResponse> createReservation(@Valid @RequestBody ReservationRequest request);

    @Operation(summary = "Получить бронирование по ID")
    @ApiResponse(responseCode = "200", description = "Бронирование найдено")
    @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    @GetMapping("/{id}")
    ResponseEntity<ReservationResponse> getReservationById(@PathVariable Long id);

    @Operation(summary = "Обновить бронирование")
    @ApiResponse(responseCode = "200", description = "Бронирование обновлено")
    @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    @ApiResponse(responseCode = "409", description = "Столик уже забронирован")
    @PutMapping("/{id}")
    ResponseEntity<ReservationResponse> updateReservation(@PathVariable Long id, @Valid @RequestBody ReservationRequest request);

    @Operation(summary = "Отменить бронирование")
    @ApiResponse(responseCode = "204", description = "Бронирование отменено")
    @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> cancelReservation(@PathVariable Long id);

    @Operation(summary = "Получить все бронирования с фильтрацией")
    @GetMapping
    ResponseEntity<PagedResponse<ReservationResponse>> getAllReservations(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) LocalDate date,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    );

    @Operation(summary = "Проверка доступных столиков")
    @GetMapping("/available-tables")
    ResponseEntity<List<Integer>> getAvailableTables(
            @RequestParam LocalDate date,
            @RequestParam int guestCount
    );

    @Operation(summary = "Получить бронирования клиента")
    @GetMapping("/customer/{customerId}")
    ResponseEntity<PagedResponse<ReservationResponse>> getReservationsByCustomer(
            @PathVariable Long customerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    );
}
