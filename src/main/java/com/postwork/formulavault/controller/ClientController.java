package com.postwork.formulavault.controller;

import com.postwork.formulavault.Service.ClientService;
import com.postwork.formulavault.dto.ApiErrorResponse;
import com.postwork.formulavault.dto.ClientRequestDto;
import com.postwork.formulavault.dto.ClientResponseDto;
import com.postwork.formulavault.dto.ClientUpdateDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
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

import java.util.List;

@RestController
@RequestMapping("/api/v1/clients")
@Tag(name = "Clients", description = "Client profile management operations")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    @Operation(
            summary = "Create a new client",
            description = "Creates a new client profile with name, phone, and optional hair type notes. Phone numbers must be unique across all clients."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Client created successfully",
                    content = @Content(schema = @Schema(implementation = ClientResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Validation error in request body",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Client with this phone number already exists",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ClientResponseDto> createClient(
            @Valid @RequestBody ClientRequestDto request) {
        ClientResponseDto created = clientService.createClient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a client by ID",
            description = "Retrieves a single client profile by their unique identifier, including the count of associated formulas."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client found",
                    content = @Content(schema = @Schema(implementation = ClientResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Client not found",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ClientResponseDto> getClientById(
            @Parameter(description = "Client ID", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(clientService.getClientById(id));
    }

    @GetMapping
    @Operation(
            summary = "Get all clients or search",
            description = "Returns all client profiles. Optionally, provide a 'search' query parameter to filter by name or phone number."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clients retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ClientResponseDto.class))))
    })
    public ResponseEntity<List<ClientResponseDto>> getAllClients(
            @Parameter(description = "Search term to filter clients by name or phone", example = "Sophia")
            @RequestParam(required = false) String search) {
        List<ClientResponseDto> clients;
        if (search != null && !search.isBlank()) {
            clients = clientService.searchClients(search);
        } else {
            clients = clientService.getAllClients();
        }
        return ResponseEntity.ok(clients);
    }

    @PatchMapping("/{id}")
    @Operation(
            summary = "Update a client",
            description = "Partially updates a client profile. Only the fields provided in the request body will be updated. Omitted fields remain unchanged."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client updated successfully",
                    content = @Content(schema = @Schema(implementation = ClientResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Client not found",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Phone number conflict",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ClientResponseDto> updateClient(
            @Parameter(description = "Client ID", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody ClientUpdateDto request) {
        return ResponseEntity.ok(clientService.updateClient(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a client",
            description = "Permanently deletes a client profile and all associated formula records. This action cannot be undone."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Client deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Client not found",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteClient(
            @Parameter(description = "Client ID", example = "1")
            @PathVariable Long id) {
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }
}