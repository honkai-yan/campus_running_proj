package com.peter.degisnpattern.campus_princh_runner.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    private Long id;
    private String title;
    private String description;
    private Double reward;
    private String pickupPlace;
    private String dropoffPlace;
    private Date deadline;
    private String status;
    private Long requesterId;
    private Long runnerId;
    private Date createdAt;
    private List<String> images;
}
