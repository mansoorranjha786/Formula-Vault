package com.postwork.formulavault.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response containing client profile information")
public class ClientResponseDto {

    @Schema(description = "Unique client identifier", example = "1")
    private Long id;

    @Schema(description = "Full name of the client", example = "Sophia Laurent")
    private String name;

    @Schema(description = "Contact phone number", example = "555-0101")
    private String phone;

    @Schema(description = "Notes about the client's hair type and history",
            example = "Fine, naturally dark brown. Prone to brassiness.")
    private String hairTypeNotes;

    @Schema(description = "Total number of formulas on record for this client", example = "3")
    private int formulaCount;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Timestamp when the client record was created", example = "2024-01-15T10:30:00")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Timestamp when the client record was last updated", example = "2024-06-20T14:45:00")
    private LocalDateTime updatedAt;
}