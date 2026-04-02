package com.postwork.formulavault.Service;


import com.postwork.formulavault.dto.FormulaRequestDto;
import com.postwork.formulavault.dto.FormulaResponseDto;
import com.postwork.formulavault.dto.FormulaUpdateDto;
import com.postwork.formulavault.dto.ProductSearchResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface FormulaService {

    FormulaResponseDto createFormula(FormulaRequestDto request);

    FormulaResponseDto getFormulaById(Long id);

    List<FormulaResponseDto> getAllFormulas();

    FormulaResponseDto updateFormula(Long id, FormulaUpdateDto request);

    void deleteFormula(Long id);

    List<FormulaResponseDto> getFormulasByClientId(Long clientId);

    ProductSearchResponseDto searchByProduct(String productName);

    List<FormulaResponseDto> searchByStylist(String stylistName);

    List<FormulaResponseDto> getFormulasByDateRange(LocalDate startDate, LocalDate endDate);
}