package com.ra.models.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "building")
public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", length = 10)
    private int id;
    @Column(name = "building_name",length = 100, nullable = false, unique = true)
    private String buildingName;
    @Column(name = "building_area")
    private Double buildingArea;
    @Column(name = "area_unit",length = 10, nullable = false)
    private String areaUnit;
    @Column(name = "start_date", nullable = false)
    private Date startDate;
    @Column(name = "time",length = 10, nullable = false)
    private int time;
    @Column(name = "time_unit",length = 10, nullable = false)
    private String timeUnit;
    @Column(name = "design", nullable = false)
    private String design;
    @Column(name = "content", nullable = false)
    private String content;
    @Column(columnDefinition = "tinyint default 1")
    private int status;

}
