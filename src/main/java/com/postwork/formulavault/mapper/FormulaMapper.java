package com.postwork.formulavault.mapper;


import com.postwork.formulavault.dto.FormulaRequestDto;
import com.postwork.formulavault.dto.FormulaResponseDto;
import com.postwork.formulavault.entity.Client;
import com.postwork.formulavault.entity.Formula;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class FormulaMapper {

    private static final String PRODUCT_DELIMITER = ",";

    public Formula toEntity(FormulaRequestDto dto, Client client) {
        return Formula.builder()
                .client(client)
                .formulaDate(dto.getFormulaDate())
                .primaryStylist(dto.getPrimaryStylist().trim())
                .productsUsed(serializeProducts(dto.getProductsUsed()))
                .mixingRatios(dto.getMixingRatios().trim())
                .processingTime(normalizeProcessingTime(dto.getProcessingTime()))
                .notes(dto.getNotes() != null ? dto.getNotes().trim() : null)
                .build();
    }

    public FormulaResponseDto toResponseDto(Formula entity) {
        return FormulaResponseDto.builder()
                .id(entity.getId())
                .clientId(entity.getClient().getId())
                .clientName(entity.getClient().getName())
                .formulaDate(entity.getFormulaDate())
                .primaryStylist(entity.getPrimaryStylist())
                .productsUsed(deserializeProducts(entity.getProductsUsed()))
                .mixingRatios(entity.getMixingRatios())
                .processingTime(entity.getProcessingTime())
                .notes(entity.getNotes())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public String serializeProducts(List<String> products) {
        return products.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .reduce((a, b) -> a + PRODUCT_DELIMITER + b)
                .orElse("");
    }

    public List<String> deserializeProducts(String productsString) {
        if (productsString == null || productsString.isBlank()) {
            return List.of();
        }
        return Arrays.stream(productsString.split(PRODUCT_DELIMITER))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    public String normalizeProcessingTime(String processingTime) {
        if (processingTime == null) {
            return null;
        }
        String trimmed = processingTime.trim().toLowerCase();
        // Already validated by @ProcessingTimeFormat, just normalize spacing
        return trimmed.replaceAll("\\s+", " ");
    }
}