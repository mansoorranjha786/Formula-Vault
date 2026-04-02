package com.postwork.formulavault.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response for product search across all formulas")
public class ProductSearchResponseDto {

    @Schema(description = "The product search term used", example = "Wella Koleston")
    private String searchTerm;

    @Schema(description = "Number of matching formulas found", example = "3")
    private int matchCount;

    @Schema(description = "List of formulas containing the searched product")
    private List<FormulaResponseDto> formulas;
}