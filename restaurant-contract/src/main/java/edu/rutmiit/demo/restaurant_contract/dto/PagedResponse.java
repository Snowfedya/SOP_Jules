package edu.rutmiit.demo.restaurant_contract.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class PagedResponse<T> extends RepresentationModel<PagedResponse<T>> {
    private List<T> content;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
}
