package com.postwork.formulavault.controller;


import com.postwork.formulavault.Service.FormulaService;
import com.postwork.formulavault.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/formulas")
@Tag(name = "Formulas", description = "Color formula record operations")
public class FormulaController {

    private final FormulaService formulaService;

    public FormulaController(FormulaService formulaService) {
        this.formulaService = formulaService;
    }

    @PostMapping
    @Operation(
            summary = "Create a new formula",
            description = "Creates a new color formula record linked to an existing client. The client must exist before creating a formula. Processing time must be in the format '<number> minutes' (e.g., '35 minutes')."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Formula created successfully",
                    content = @Content(schema = @Schema(implementation = FormulaResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Validation error in request body",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Referenced client not found",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<FormulaResponseDto> createFormula(
            @Valid @RequestBody FormulaRequestDto request) {
        FormulaResponseDto created = formulaService.createFormula(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a formula by ID",
            description = "Retrieves a single formula record by its unique identifier, including the associated client name."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Formula found",
                    content = @Content(schema = @Schema(implementation = FormulaResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Formula not found",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<FormulaResponseDto> getFormulaById(
            @Parameter(description = "Formula ID", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(formulaService.getFormulaById(id));
    }

    @GetMapping
    @Operation(
            summary = "Get all formulas",
            description = "Returns all formula records ordered by date (most recent first). Use the filter endpoints below for targeted searches."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Formulas retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = FormulaResponseDto.class))))
    })
    public ResponseEntity<List<FormulaResponseDto>> getAllFormulas() {
        return ResponseEntity.ok(formulaService.getAllFormulas());
    }

    @PatchMapping("/{id}")
    @Operation(
            summary = "Update a formula",
            description = "Partially updates a formula record. Only the fields provided will be updated. The client association cannot be changed after creation."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Formula updated successfully",
                    content = @Content(schema = @Schema(implementation = FormulaResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Formula not found",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<FormulaResponseDto> updateFormula(
            @Parameter(description = "Formula ID", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody FormulaUpdateDto request) {
        return ResponseEntity.ok(formulaService.updateFormula(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a formula",
            description = "Permanently deletes a formula record. This action cannot be undone."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Formula deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Formula not found",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteFormula(
            @Parameter(description = "Formula ID", example = "1")
            @PathVariable Long id) {
        formulaService.deleteFormula(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/client/{clientId}")
    @Operation(
            summary = "Get formulas by client ID",
            description = "Retrieves all formula records associated with a specific client, ordered by date (most recent first). This is the primary way a stylist would look up a client's color history."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Formulas retrieved for client",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = FormulaResponseDto.class)))),
            @ApiResponse(responseCode = "404", description = "Client not found",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<FormulaResponseDto>> getFormulasByClientId(
            @Parameter(description = "Client ID", example = "1")
            @PathVariable Long clientId) {
        return ResponseEntity.ok(formulaService.getFormulasByClientId(clientId));
    }

    @GetMapping("/search/product")
    @Operation(
            summary = "Search formulas by product",
            description = "Searches across all formulas for a specific product name. Useful for identifying which clients are affected when a product is discontinued or recalled. The search is case-insensitive and matches partial product names."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product search results",
                    content = @Content(schema = @Schema(implementation = ProductSearchResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Missing search term",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ProductSearchResponseDto> searchByProduct(
            @Parameter(description = "Product name to search for", example = "Wella Koleston",
                    required = true)
            @RequestParam String name) {
        return ResponseEntity.ok(formulaService.searchByProduct(name));
    }

    @GetMapping("/search/stylist")
    @Operation(
            summary = "Search formulas by stylist",
            description = "Retrieves all formulas created by a specific stylist. Case-insensitive partial matching."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stylist search results",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = FormulaResponseDto.class)))),
            @ApiResponse(responseCode = "400", description = "Missing search term",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<FormulaResponseDto>> searchByStylist(
            @Parameter(description = "Stylist name to search for", example = "Elena",
                    required = true)
            @RequestParam String name) {
        return ResponseEntity.ok(formulaService.searchByStylist(name));
    }

    @GetMapping("/search/date-range")
    @Operation(
            summary = "Search formulas by date range",
            description = "Retrieves all formulas within a specified date range, inclusive of both start and end dates."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Date range search results",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = FormulaResponseDto.class)))),
            @ApiResponse(responseCode = "400", description = "Invalid date range",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<FormulaResponseDto>> searchByDateRange(
            @Parameter(description = "Start date (inclusive)", example = "2024-01-01",
                    required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @Parameter(description = "End date (inclusive)", example = "2024-12-31",
                    required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(formulaService.getFormulasByDateRange(startDate, endDate));
    }
}