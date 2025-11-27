package com.ra.module3_11_27.dto;

import com.ra.module3_11_27.model.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class WorkDto {
    @NotNull(message = "Không được để trống")
    private int id;
   @NotBlank(message = "Không được để trống")
    private String workingName;
    @NotBlank(message = "Không được để trống")
    private String personName;
   @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    private float duration;
    @NotBlank(message = "Không được để trống")
    private String duration_unit;
    @NotBlank(message = "Không được để trống")
    private String workingDescription;
    @NotBlank(message = "Không được để trống")
    private String workingProgress;
    private MultipartFile workingImage;
    @Enumerated(EnumType.STRING)
    private Status status;
}
