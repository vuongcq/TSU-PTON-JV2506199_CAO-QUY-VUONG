package com.ra.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkingManagerDTO {

    private int manageId;

    @NotBlank(message = "Tên công việc không được để trống")
    private String workingName;

    @NotBlank(message = "Tên người thực hiện không được để trống")
    private String personName;

    @NotNull(message = "Ngày bắt đầu không được để trống")
    @DateTimeFormat(pattern ="yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull(message = "Thời gian thực hiện không được để trống")
    private Float duration;

    @NotBlank(message = "Đơn vị tính thời gian thực hiện không được để trống")
    private String durationUnit;

    @NotBlank(message = "Mô tả công việc không được để trống")
    private String workingDescription;

    @NotBlank(message = "Tiến độ công việc không được để trống")
    private String workingProgress;

    private MultipartFile workingImageFile;

    private String existingImageUrl;

    private Integer status = 1;

}
