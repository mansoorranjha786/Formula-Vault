package com.postwork.formulavault.dto;

import com.postwork.formulavault.validation.ProcessingTimeFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request body for creating a new color formula record")
public class FormulaRequestDto {

    @NotNull(message = "Client ID is required")
    @Schema(description = "ID of the client this formula belongs to", example = "1")
    private Long clientId;

    @NotNull(message = "Formula date is required")
    @PastOrPresent(message = "Formula date cannot be in the future")
    @Schema(description = "Date the formula was applied", example = "2024-06-15")
    private LocalDate formulaDate;

    @NotBlank(message = "Primary stylist name is required")
    @Size(min = 2, max = 150, message = "Primary stylist name must be between 2 and 150 characters")
    @Schema(description = "Name of the primary stylist who performed the service",
            example = "Elena Vasquez")
    private String primaryStylist;

    @NotEmpty(message = "At least one product must be specified")
    @Schema(description = "List of products/dyes/developers used in the formula",
            example = "[\"Wella Koleston 6/0\", \"Wella Koleston 7/1\", \"Welloxon Perfect 20vol\"]")
    private List<@NotBlank(message = "Product name cannot be blank") String> productsUsed;

    @NotBlank(message = "Mixing ratios are required")
    @Size(max = 500, message = "Mixing ratios must not exceed 500 characters")
    @Schema(description = "The mixing ratios for the products (e.g., 1:2, 1:1:2)",
            example = "1:1:2")
    private String mixingRatios;

    @NotBlank(message = "Processing time is required")
    @ProcessingTimeFormat
    @Schema(description = "Processing/development time. Must follow the format: '<number> minutes' (e.g., '35 minutes')",
            example = "35 minutes")
    private String processingTime;

    @Size(max = 2000, message = "Notes must not exceed 2000 characters")
    @Schema(description = "Additional notes about the formula application, observations, or results",
            example = "Base color refresh. Applied root to ends. Good gray coverage achieved.")
    private String notes;
}