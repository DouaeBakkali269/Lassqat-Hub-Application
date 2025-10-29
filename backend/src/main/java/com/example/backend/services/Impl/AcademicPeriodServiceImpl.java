package com.example.backend.services.Impl;

import com.example.backend.dtos.AcademicPeriodDTO;
import com.example.backend.entities.AcademicPeriod;
import com.example.backend.mappers.EntityMapper;
import com.example.backend.repositories.AcademicPeriodRepository;
import com.example.backend.services.AcademicPeriodService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AcademicPeriodServiceImpl implements AcademicPeriodService {

    private AcademicPeriodRepository academicPeriodRepository;
    private EntityMapper entityMapper;

    @Override
    public AcademicPeriodDTO createAcademicPeriod(AcademicPeriodDTO academicPeriodDTO) {
        AcademicPeriod academicPeriod = entityMapper.dtoToEntity(academicPeriodDTO);
        academicPeriodRepository.save(academicPeriod);
        return entityMapper.entityToDto(academicPeriod);
    }

    @Override
    public AcademicPeriodDTO getAcademicPeriodById(Long id) {
        AcademicPeriod academicPeriod = academicPeriodRepository.findById(id).orElseThrow();
        return entityMapper.entityToDto(academicPeriod);
    }

    @Override
    public AcademicPeriodDTO updateAcademicPeriod(Long id, AcademicPeriodDTO academicPeriodDTO) {
        AcademicPeriod academicPeriod= academicPeriodRepository.findById(id).orElseThrow();
        academicPeriod.setSemester(academicPeriodDTO.getSemester());
        academicPeriod.setPeriod_order(academicPeriodDTO.getPeriod_order());
        academicPeriod.setStartDate(academicPeriodDTO.getStartDate());
        academicPeriod.setEndDate(academicPeriodDTO.getEndDate());
        academicPeriod.setLabel(academicPeriodDTO.getLabel());
        academicPeriodRepository.save(academicPeriod);
        return entityMapper.entityToDto(academicPeriod);
    }

    @Override
    public void deleteAcademicPeriod(Long id) {
        academicPeriodRepository.deleteById(id);
    }
}
