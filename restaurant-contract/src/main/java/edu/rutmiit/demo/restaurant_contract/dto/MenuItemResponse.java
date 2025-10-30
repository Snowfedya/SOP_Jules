package edu.rutmiit.demo.restaurant_contract.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Relation(collectionRelation = "menuItems", itemRelation = "menuItem")
public class MenuItemResponse extends RepresentationModel<MenuItemResponse> {
    private Long id;
    private String name;
    private String description;
    private String category;
    private BigDecimal price;
    private Boolean available;
}
