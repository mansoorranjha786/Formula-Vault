package com.postwork.formulavault.Service;


import com.postwork.formulavault.dto.FormulaRequestDto;
import com.postwork.formulavault.dto.FormulaResponseDto;
import com.postwork.formulavault.dto.FormulaUpdateDto;
import com.postwork.formulavault.dto.ProductSearchResponseDto;
import com.postwork.formulavault.entity.Client;
import com.postwork.formulavault.entity.Formula;
import com.postwork.formulavault.exception.ResourceNotFoundException;
import com.postwork.formulavault.mapper.FormulaMapper;
import com.postwork.formulavault.repository.ClientRepository;
import com.postwork.formulavault.repository.FormulaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class FormulaServiceImpl implements FormulaService {

    private final FormulaRepository formulaRepository;
    private final ClientRepository clientRepository;
    private final FormulaMapper formulaMapper;

    public FormulaServiceImpl(FormulaRepository formulaRepository,
                              ClientRepository clientRepository,
                              FormulaMapper formulaMapper) {
        this.formulaRepository = formulaRepository;
        this.clientRepository = clientRepository;
        this.formulaMapper = formulaMapper;
    }

    @Override
    public FormulaResponseDto createFormula(FormulaRequestDto request) {
        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Client", "id", request.getClientId()));

        Formula formula = formulaMapper.toEntity(request, client);
        Formula saved = formulaRepository.save(formula);

        // Reload with client data for complete response
        Formula loaded = formulaRepository.findByIdWithClient(saved.getId())
                .orElse(saved);
        return formulaMapper.toResponseDto(loaded);
    }

    @Override
    @Transactional(readOnly = true)
    public FormulaResponseDto getFormulaById(Long id) {
        Formula formula = formulaRepository.findByIdWithClient(id)
                .orElseThrow(() -> new ResourceNotFoundException("Formula", "id", id));
        return formulaMapper.toResponseDto(formula);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FormulaResponseDto> getAllFormulas() {
        return formulaRepository.findAllWithClient().stream()
                .map(formulaMapper::toResponseDto)
                .toList();
    }

    @Override
    public FormulaResponseDto updateFormula(Long id, FormulaUpdateDto request) {
        Formula formula = formulaRepository.findByIdWithClient(id)
                .orElseThrow(() -> new ResourceNotFoundException("Formula", "id", id));

        if (request.getFormulaDate() != null) {
            formula.setFormulaDate(request.getFormulaDate());
        }

        if (request.getPrimaryStylist() != null && !request.getPrimaryStylist().isBlank()) {
            formula.setPrimaryStylist(request.getPrimaryStylist().trim());
        }

        if (request.getProductsUsed() != null && !request.getProductsUsed().isEmpty()) {
            formula.setProductsUsed(formulaMapper.serializeProducts(request.getProductsUsed()));
        }

        if (request.getMixingRatios() != null && !request.getMixingRatios().isBlank()) {
            formula.setMixingRatios(request.getMixingRatios().trim());
        }

        if (request.getProcessingTime() != null && !request.getProcessingTime().isBlank()) {
            formula.setProcessingTime(formulaMapper.normalizeProcessingTime(request.getProcessingTime()));
        }

        if (request.getNotes() != null) {
            formula.setNotes(request.getNotes().trim());
        }

        Formula updated = formulaRepository.save(formula);
        return formulaMapper.toResponseDto(updated);
    }

    @Override
    public void deleteFormula(Long id) {
        Formula formula = formulaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Formula", "id", id));
        formulaRepository.delete(formula);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FormulaResponseDto> getFormulasByClientId(Long clientId) {
        if (!clientRepository.existsById(clientId)) {
            throw new ResourceNotFoundException("Client", "id", clientId);
        }
        return formulaRepository.findByClientIdOrderByFormulaDateDesc(clientId).stream()
                .map(formulaMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductSearchResponseDto searchByProduct(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product search term cannot be empty");
        }

        String searchTerm = productName.trim();
        List<FormulaResponseDto> formulas = formulaRepository.searchByProduct(searchTerm).stream()
                .map(formulaMapper::toResponseDto)
                .toList();

        return ProductSearchResponseDto.builder()
                .searchTerm(searchTerm)
                .matchCount(formulas.size())
                .formulas(formulas)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FormulaResponseDto> searchByStylist(String stylistName) {
        if (stylistName == null || stylistName.isBlank()) {
            throw new IllegalArgumentException("Stylist name search term cannot be empty");
        }
        return formulaRepository.searchByStylist(stylistName.trim()).stream()
                .map(formulaMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FormulaResponseDto> getFormulasByDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before or equal to end date");
        }
        return formulaRepository.findByDateRange(startDate, endDate).stream()
                .map(formulaMapper::toResponseDto)
                .toList();
    }
}