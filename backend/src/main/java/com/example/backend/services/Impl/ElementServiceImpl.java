package com.example.backend.services.Impl;

import com.example.backend.dtos.ElementDTO;
import com.example.backend.entities.Element;
import com.example.backend.entities.Module;
import com.example.backend.mappers.EntityMapper;
import com.example.backend.repositories.ElementRepository;
import com.example.backend.repositories.ModuleRepository;
import com.example.backend.services.ElementService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor

public class ElementServiceImpl implements ElementService {

    private ElementRepository elementRepository;
    private EntityMapper entityMapper;
    private ModuleRepository moduleRepository;

    @Override
    public ElementDTO createElement(ElementDTO elementDTO) {
        Module module = moduleRepository.findById(elementDTO.getModuleId()).orElseThrow();
        Element element = entityMapper.dtoToEntity(elementDTO);
        elementRepository.save(element);
        module.getElements().add(element);
        return entityMapper.entityToDto(element);
    }

    @Override
    public ElementDTO getElementById(Long id) {
            Element element = elementRepository.findById(id).orElseThrow();
            return entityMapper.entityToDto(element);
    }

    @Override
    public ElementDTO updateElement(Long id, ElementDTO elementDTO) {
        Element element = elementRepository.findById(id).orElseThrow();

        element.setName(elementDTO.getName());
        elementRepository.save(element);
        return entityMapper.entityToDto(element);
    }

    @Override
    public void deleteElement(Long id) {
        elementRepository.deleteById(id);
    }
}
