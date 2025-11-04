package com.ra.models.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BuildingRequestDTO {
    @NotBlank(message = "Tên không được để trống")
    private String buildingName;
    @NotNull(message = "Diện tích không được để trống")
    private Double buildingArea;
    @NotBlank(message = "Đơn vị diện tích không được để trống")
    private String areaUnit;
    @NotNull(message = "ngày khởi công không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startDate;
    @NotNull(message = "Thời gian thi công không được để trống")
    private int time;
    @NotBlank(message = "Đơn vị thời gian không được để trống")
    private String timeUnit;
    @NotNull(message = "Url không được để trống")
    private MultipartFile design;
    @NotBlank(message = "Mô tả không được để trông")
    private String content;
    @Column(columnDefinition = "tinyint default 1")
    private int status;
}
