package com.postwork.formulavault.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response containing color formula record details")
public class FormulaResponseDto {

    @Schema(description = "Unique formula identifier", example = "1")
    private Long id;

    @Schema(description = "ID of the associated client", example = "1")
    private Long clientId;

    @Schema(description = "Name of the associated client", example = "Sophia Laurent")
    private String clientName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Date the formula was applied", example = "2024-06-15")
    private LocalDate formulaDate;

    @Schema(description = "Name of the primary stylist", example = "Elena Vasquez")
    private String primaryStylist;

    @Schema(description = "List of products used",
            example = "[\"Wella Koleston 6/0\", \"Wella Koleston 7/1\", \"Welloxon Perfect 20vol\"]")
    private List<String> productsUsed;

    @Schema(description = "Mixing ratios for the products", example = "1:1:2")
    private String mixingRatios;

    @Schema(description = "Processing/development time", example = "35 minutes")
    private String processingTime;

    @Schema(description = "Additional notes about the formula",
            example = "Base color refresh. Applied root to ends.")
    private String notes;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Timestamp when the formula was created", example = "2024-06-15T10:30:00")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Timestamp when the formula was last updated", example = "2024-06-15T10:30:00")
    private LocalDateTime updatedAt;
}