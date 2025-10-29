package com.example.backend.services;

import com.example.backend.dtos.AcademicPeriodDTO;

public interface AcademicPeriodService {
    AcademicPeriodDTO createAcademicPeriod(AcademicPeriodDTO academicPeriodDTO);
    AcademicPeriodDTO getAcademicPeriodById(Long id);
    AcademicPeriodDTO updateAcademicPeriod(Long id, AcademicPeriodDTO academicPeriodDTO);
    void deleteAcademicPeriod(Long id);
}
