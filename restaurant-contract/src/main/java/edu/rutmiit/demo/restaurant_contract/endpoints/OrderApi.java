package edu.rutmiit.demo.restaurant_contract.endpoints;

import edu.rutmiit.demo.restaurant_contract.dto.OrderRequest;
import edu.rutmiit.demo.restaurant_contract.dto.OrderResponse;
import edu.rutmiit.demo.restaurant_contract.dto.PagedResponse;
import edu.rutmiit.demo.restaurant_contract.dto.StatusResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Tag(name = "Заказы", description = "API для управления заказами")
@RequestMapping("/api/v1/orders")
public interface OrderApi {

    @Operation(summary = "Создать новый заказ")
    @ApiResponse(responseCode = "201", description = "Заказ создан")
    @PostMapping
    ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest request);

    @Operation(summary = "Получить заказ по ID")
    @ApiResponse(responseCode = "200", description = "Заказ найден")
    @ApiResponse(responseCode = "404", description = "Заказ не найден")
    @GetMapping("/{id}")
    ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id);

    @Operation(summary = "Обновить заказ")
    @ApiResponse(responseCode = "200", description = "Заказ обновлен")
    @ApiResponse(responseCode = "404", description = "Заказ не найден")
    @PutMapping("/{id}")
    ResponseEntity<OrderResponse> updateOrder(@PathVariable Long id, @Valid @RequestBody OrderRequest request);

    @Operation(summary = "Получить все заказы с фильтрацией")
    @GetMapping
    ResponseEntity<PagedResponse<OrderResponse>> getAllOrders(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) LocalDate date,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    );

    @Operation(summary = "Изменение статуса заказа")
    @ApiResponse(responseCode = "200", description = "Статус заказа обновлен")
    @ApiResponse(responseCode = "404", description = "Заказ не найден")
    @PutMapping("/{id}/status")
    ResponseEntity<OrderResponse> updateOrderStatus(@PathVariable Long id, @RequestBody String status);

    @Operation(summary = "Получить заказы клиента")
    @GetMapping("/customer/{customerId}")
    ResponseEntity<PagedResponse<OrderResponse>> getOrdersByCustomer(
            @PathVariable Long customerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    );

    @Operation(summary = "Получить популярные блюда")
    @GetMapping("/analytics/popular-dishes")
    ResponseEntity<?> getPopularDishes();

    @Operation(summary = "Получить выручку по периодам")
    @GetMapping("/analytics/revenue")
    ResponseEntity<?> getRevenue(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate
    );
}
