package com.postwork.formulavault.Service;



import com.postwork.formulavault.dto.ClientRequestDto;
import com.postwork.formulavault.dto.ClientResponseDto;
import com.postwork.formulavault.dto.ClientUpdateDto;

import java.util.List;

public interface ClientService {

    ClientResponseDto createClient(ClientRequestDto request);

    ClientResponseDto getClientById(Long id);

    List<ClientResponseDto> getAllClients();

    ClientResponseDto updateClient(Long id, ClientUpdateDto request);

    void deleteClient(Long id);

    List<ClientResponseDto> searchClients(String query);
}