package com.example.backend.services;

import com.example.backend.dtos.ModuleDTO;

public interface ModuleService {
    ModuleDTO createModule(ModuleDTO moduleDTO);
    ModuleDTO getModuleById(Long id);
    ModuleDTO updateModule(Long id, ModuleDTO moduleDTO);
    void deleteModule(Long id);
}
