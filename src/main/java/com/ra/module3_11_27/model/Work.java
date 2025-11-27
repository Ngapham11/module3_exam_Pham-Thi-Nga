package com.ra.module3_11_27.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "work")
public class Work {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
@Column(name = "working_name")
private String workingName;
@Column(name = "person_name")
    private String personName;
@Column(name = "start_date")
    private LocalDate date;
private float duration;
private String duration_unit;
@Column(name = "working_description")
    private String workingDescription;
@Column(name = "working_progress")
    private String workingProgress;
@Column(name = "working_image")
    private String workingImage;
@Enumerated(EnumType.STRING)
private Status status;
}
