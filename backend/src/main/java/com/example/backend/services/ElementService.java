package com.example.backend.services;

import com.example.backend.dtos.ElementDTO;

public interface ElementService {
    ElementDTO createElement(ElementDTO elementDTO);
    ElementDTO getElementById(Long id);
    ElementDTO updateElement(Long id, ElementDTO elementDTO);
    void deleteElement(Long id);
}
