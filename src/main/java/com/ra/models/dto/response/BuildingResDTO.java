package com.ra.models.dto.response;

import com.ra.models.entity.Building;
import jakarta.persistence.Column;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BuildingResDTO {
    private int id;
    private String buildingName;
    private Double buildingArea;
    private String areaUnit;
    private Date startDate;
    private int time;
    private String timeUnit;
    private String design;
    private String content;
    private String status;
    public BuildingResDTO(Building building) {
        this.id = building.getId();
        this.buildingName = building.getBuildingName();
        this.buildingArea = building.getBuildingArea();
        this.areaUnit = building.getAreaUnit();
        this.startDate = building.getStartDate();
        this.time = building.getTime();
        this.timeUnit = building.getTimeUnit();
        this.design = building.getDesign();
        this.content = building.getContent();
        this.status = building.getStatus()==1?"Đang thực hiện":(building.getStatus()==2?"Đã hoàn thành":"Đã hủy");
    }
}
