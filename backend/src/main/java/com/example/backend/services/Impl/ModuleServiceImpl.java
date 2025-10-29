package com.example.backend.services.Impl;

import com.example.backend.dtos.ModuleDTO;
import com.example.backend.entities.AcademicPeriod;
import com.example.backend.entities.Module;
import com.example.backend.mappers.EntityMapper;
import com.example.backend.repositories.AcademicPeriodRepository;
import com.example.backend.repositories.ModuleRepository;
import com.example.backend.services.ModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class ModuleServiceImpl implements ModuleService {

    private ModuleRepository moduleRepository;
    private EntityMapper entityMapper;
    private AcademicPeriodRepository academicPeriodRepository;

    @Override
    public ModuleDTO createModule(ModuleDTO moduleDTO) {
        AcademicPeriod academicPeriod = academicPeriodRepository.findById(moduleDTO.getAcademicPeriodId()).orElseThrow();
        Module module = new Module();
        module.setName(moduleDTO.getName());
        module.setAcademicPeriod(academicPeriod);
        moduleRepository.save(module);
        return entityMapper.entityToDto(module);
    }

    @Override
    public ModuleDTO getModuleById(Long id) {
        Module module = moduleRepository.findById(id).orElseThrow();
        return entityMapper.entityToDto(module);
    }

    @Override
    public ModuleDTO updateModule(Long id, ModuleDTO moduleDTO) {
            Module module = moduleRepository.findById(id).orElseThrow();
            module.setName(moduleDTO.getName());
            moduleRepository.save(module);
            return entityMapper.entityToDto(module);
    }

    @Override
    public void deleteModule(Long id) {
        academicPeriodRepository.deleteById(id);
    }
}
