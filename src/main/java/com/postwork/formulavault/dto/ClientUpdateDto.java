package com.postwork.formulavault.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request body for updating an existing client profile. All fields are optional; only provided fields will be updated.")
public class ClientUpdateDto {

    @Size(min = 2, max = 150, message = "Name must be between 2 and 150 characters")
    @Schema(description = "Full name of the client", example = "Sophia Laurent-Miller")
    private String name;

    @Pattern(regexp = "^[0-9\\-+()\\s]{7,20}$",
            message = "Phone number must be 7-20 characters and contain only digits, hyphens, plus signs, parentheses, or spaces")
    @Schema(description = "Contact phone number", example = "555-0199")
    private String phone;

    @Size(max = 1000, message = "Hair type notes must not exceed 1000 characters")
    @Schema(description = "Notes about the client's hair type, texture, history, and sensitivities",
            example = "Fine, naturally dark brown. Prone to brassiness. Updated: now using bond-building treatments.")
    private String hairTypeNotes;
}