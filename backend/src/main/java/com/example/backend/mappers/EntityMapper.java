package com.example.backend.mappers;

import com.example.backend.dtos.*;
import com.example.backend.entities.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE, // Optional: Ignore null DTO fields during updates
        uses = { EntityMapper.class } // Allows the mapper to call itself for nested objects like QuizQuestionpublic interface EntityMapper {
)
public interface EntityMapper {

    // AcademicPeriod mapping
    AcademicPeriodDTO entityToDto(AcademicPeriod academicPeriod);
    AcademicPeriod dtoToEntity(AcademicPeriodDTO academicPeriodDTO);

    // module mapping
    @Mapping(target = "academicPeriodId" , source = "academicPeriod.id")
    ModuleDTO entityToDto(com.example.backend.entities.Module module);

    @Mapping(target = "academicPeriod.id", source = "academicPeriodId")
    com.example.backend.entities.Module dtoToEntity(ModuleDTO moduleDTO);

    // Element mapping
    @Mapping(target = "moduleId", source = "module.id")
    ElementDTO entityToDto(Element element);
    @Mapping(target = "module.id", source = "moduleId")
    Element dtoToEntity(ElementDTO elementDTO);

    //Session mapping

    @Mapping(target = "elementId", source = "element.id")
    SessionDTO entityToDto(Session session);
    @Mapping(target = "element.id", source = "elementId")
    Session dtoToEntity(SessionDTO sessionDTO);

    //user mapping
    UserDTO entityToDto(Users user);
    Users dtoToEntity(UserDTO userDTO);
}
