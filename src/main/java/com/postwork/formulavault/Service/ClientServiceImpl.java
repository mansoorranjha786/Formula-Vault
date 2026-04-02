package com.postwork.formulavault.Service;


import com.postwork.formulavault.dto.ClientRequestDto;
import com.postwork.formulavault.dto.ClientResponseDto;
import com.postwork.formulavault.dto.ClientUpdateDto;
import com.postwork.formulavault.entity.Client;
import com.postwork.formulavault.exception.DuplicateResourceException;
import com.postwork.formulavault.exception.ResourceNotFoundException;
import com.postwork.formulavault.mapper.ClientMapper;
import com.postwork.formulavault.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientServiceImpl(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public ClientResponseDto createClient(ClientRequestDto request) {
        String normalizedPhone = request.getPhone().trim();
        if (clientRepository.existsByPhone(normalizedPhone)) {
            throw new DuplicateResourceException(
                    "A client with phone number '" + normalizedPhone + "' already exists");
        }

        Client client = clientMapper.toEntity(request);
        Client saved = clientRepository.save(client);

        // Reload with formulas for accurate count
        Client loaded = clientRepository.findByIdWithFormulas(saved.getId())
                .orElse(saved);
        return clientMapper.toResponseDto(loaded);
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponseDto getClientById(Long id) {
        Client client = clientRepository.findByIdWithFormulas(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", "id", id));
        return clientMapper.toResponseDto(client);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponseDto> getAllClients() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toResponseDto)
                .toList();
    }

    @Override
    public ClientResponseDto updateClient(Long id, ClientUpdateDto request) {
        Client client = clientRepository.findByIdWithFormulas(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", "id", id));

        if (request.getName() != null && !request.getName().isBlank()) {
            client.setName(request.getName().trim());
        }

        if (request.getPhone() != null && !request.getPhone().isBlank()) {
            String normalizedPhone = request.getPhone().trim();
            if (clientRepository.existsByPhoneAndIdNot(normalizedPhone, id)) {
                throw new DuplicateResourceException(
                        "A client with phone number '" + normalizedPhone + "' already exists");
            }
            client.setPhone(normalizedPhone);
        }

        if (request.getHairTypeNotes() != null) {
            client.setHairTypeNotes(request.getHairTypeNotes().trim());
        }

        Client updated = clientRepository.save(client);
        return clientMapper.toResponseDto(updated);
    }

    @Override
    public void deleteClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", "id", id));
        clientRepository.delete(client);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponseDto> searchClients(String query) {
        if (query == null || query.isBlank()) {
            return getAllClients();
        }
        return clientRepository.searchByNameOrPhone(query.trim()).stream()
                .map(clientMapper::toResponseDto)
                .toList();
    }
}