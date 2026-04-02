package com.postwork.formulavault.mapper;

import com.postwork.formulavault.dto.ClientRequestDto;
import com.postwork.formulavault.dto.ClientResponseDto;
import com.postwork.formulavault.entity.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequestDto dto) {
        return Client.builder()
                .name(dto.getName().trim())
                .phone(dto.getPhone().trim())
                .hairTypeNotes(dto.getHairTypeNotes() != null ? dto.getHairTypeNotes().trim() : null)
                .build();
    }

    public ClientResponseDto toResponseDto(Client entity) {
        return ClientResponseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .phone(entity.getPhone())
                .hairTypeNotes(entity.getHairTypeNotes())
                .formulaCount(entity.getFormulas() != null ? entity.getFormulas().size() : 0)
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}