package com.postwork.formulavault.dto;

import com.postwork.formulavault.validation.ProcessingTimeFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "Request body for updating an existing formula. All fields are optional; only provided fields will be updated.")
public class FormulaUpdateDto {

    @PastOrPresent(message = "Formula date cannot be in the future")
    @Schema(description = "Date the formula was applied", example = "2024-06-15")
    private LocalDate formulaDate;

    @Size(min = 2, max = 150, message = "Primary stylist name must be between 2 and 150 characters")
    @Schema(description = "Name of the primary stylist", example = "Elena Vasquez")
    private String primaryStylist;

    @Schema(description = "List of products used",
            example = "[\"Wella Koleston 6/0\", \"Welloxon Perfect 20vol\"]")
    private List<@NotBlank(message = "Product name cannot be blank") String> productsUsed;

    @Size(max = 500, message = "Mixing ratios must not exceed 500 characters")
    @Schema(description = "Mixing ratios", example = "1:2")
    private String mixingRatios;

    @ProcessingTimeFormat
    @Schema(description = "Processing time in format '<number> minutes'", example = "40 minutes")
    private String processingTime;

    @Size(max = 2000, message = "Notes must not exceed 2000 characters")
    @Schema(description = "Additional notes", example = "Updated processing time after consultation.")
    private String notes;
}