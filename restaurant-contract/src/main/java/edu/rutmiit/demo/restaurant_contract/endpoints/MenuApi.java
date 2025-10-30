package edu.rutmiit.demo.restaurant_contract.endpoints;

import edu.rutmiit.demo.restaurant_contract.dto.MenuItemResponse;
import edu.rutmiit.demo.restaurant_contract.dto.PagedResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Меню", description = "API для управления меню")
@RequestMapping("/api/v1/menu")
public interface MenuApi {

    @Operation(summary = "Получить меню с фильтрацией по категориям")
    @GetMapping
    ResponseEntity<PagedResponse<MenuItemResponse>> getMenu(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean available,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    );

    @Operation(summary = "Получить позицию меню по ID")
    @ApiResponse(responseCode = "200", description = "Позиция найдена")
    @ApiResponse(responseCode = "404", description = "Позиция не найдена")
    @GetMapping("/{id}")
    ResponseEntity<MenuItemResponse> getMenuItemById(@PathVariable Long id);

    @Operation(summary = "Получить все категории меню")
    @GetMapping("/categories")
    ResponseEntity<List<String>> getMenuCategories();
}
