package com.example.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AcademicPeriodDTO {
    private Long id;
    private String semester;
    private Long period_order;
    private Date startDate;
    private Date endDate;
    private String label;
}
