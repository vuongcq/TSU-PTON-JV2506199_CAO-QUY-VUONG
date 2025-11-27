package com.ra.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "working_manager")
public class WorkingManager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "manage_id")
    private int manageId;

    @Column(name = "working_name", nullable = false)
    private String workingName;

    @Column(name = "person_name", nullable = false)
    private String personName;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "duration", nullable = false)
    private Float duration;

    @Column(name = "duration_unit", nullable = false)
    private String durationUnit;

    @Column(name = "working_description", nullable = false)
    private String workingDescription;

    @Column(name = "working_progress", nullable = false)
    private String workingProgress;

    @Column(name = "working_images")
    private String workingImages;

    @Column (name = "status", nullable = false)
    private int status =1;

}
