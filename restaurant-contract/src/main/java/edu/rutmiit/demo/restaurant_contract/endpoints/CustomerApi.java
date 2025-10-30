package edu.rutmiit.demo.restaurant_contract.endpoints;

import edu.rutmiit.demo.restaurant_contract.dto.CustomerRequest;
import edu.rutmiit.demo.restaurant_contract.dto.CustomerResponse;
import edu.rutmiit.demo.restaurant_contract.dto.PagedResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Клиенты", description = "API для управления клиентами")
@RequestMapping("/api/v1/customers")
public interface CustomerApi {

    @Operation(summary = "Создать нового клиента")
    @ApiResponse(responseCode = "201", description = "Клиент создан")
    @PostMapping
    ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequest request);

    @Operation(summary = "Получить клиента по ID")
    @ApiResponse(responseCode = "200", description = "Клиент найден")
    @ApiResponse(responseCode = "404", description = "Клиент не найден")
    @GetMapping("/{id}")
    ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id);

    @Operation(summary = "Обновить данные клиента")
    @ApiResponse(responseCode = "200", description = "Данные клиента обновлены")
    @ApiResponse(responseCode = "404", description = "Клиент не найден")
    @PutMapping("/{id}")
    ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long id, @Valid @RequestBody CustomerRequest request);

    @Operation(summary = "Удалить клиента")
    @ApiResponse(responseCode = "204", description = "Клиент удален")
    @ApiResponse(responseCode = "404", description = "Клиент не найден")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteCustomer(@PathVariable Long id);

    @Operation(summary = "Получить всех клиентов с фильтрацией")
    @GetMapping
    ResponseEntity<PagedResponse<CustomerResponse>> getAllCustomers(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phone,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    );
}
