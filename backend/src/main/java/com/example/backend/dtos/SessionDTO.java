package com.example.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionDTO {
    private Long id;

    private String title;
    private String description;
    private Date date;
    private String debutHour;
    private String endHour;

    private  String Link;

    private Long[] authorsIds;
    private Long elementId;

}
