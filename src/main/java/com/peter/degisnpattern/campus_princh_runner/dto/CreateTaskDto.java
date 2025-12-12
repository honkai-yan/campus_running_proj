package com.peter.degisnpattern.campus_princh_runner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateTaskDto {
    private String title;
    private String description;
    private Double reward;
    private String pickupPlace;
    private String dropoffPlace;
    private Date deadline;
    private List<String> images;
}
