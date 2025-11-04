package com.ra.controllers;

import com.ra.models.dto.request.BuildingRequestDTO;
import com.ra.models.dto.response.ApiResponse;
import com.ra.models.dto.response.BuildingResDTO;
import com.ra.services.BuildingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/buildings")
public class BuildingController {
    private final BuildingService buildingService;

    @GetMapping
    public ResponseEntity<?> getAllBuildings(@PageableDefault(page = 0, size = 5) Pageable pageable, @RequestParam(defaultValue = "") String nameSearch) {
        Page<BuildingResDTO> buildingResDTOs = buildingService.getAllBuildingByBuildingName(nameSearch, pageable);
        return new ResponseEntity<>(
                ApiResponse.builder()
                        .success(true)
                        .message("get all buildings successfully")
                        .data(buildingResDTOs.getContent())
                        .build(), HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<?> createBuilding(@Valid @ModelAttribute BuildingRequestDTO buildingRequestDTO) {
        BuildingResDTO buildingResDTO = buildingService.save(buildingRequestDTO);
        return new ResponseEntity<>(
                ApiResponse.builder()
                        .success(true)
                        .message("create building successfully")
                        .data(buildingResDTO)
                        .httpStatus(HttpStatus.CREATED.value())
                        .build()
                , HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update (@Valid @ModelAttribute BuildingRequestDTO buildingRequestDTO, @PathVariable int id) {
        BuildingResDTO updateBuildingRes = buildingService.update(buildingRequestDTO, id);
        return new ResponseEntity<>(
                ApiResponse.builder()
                        .success(true)
                        .message("update building successfully")
                        .data(updateBuildingRes)
                        .httpStatus(HttpStatus.OK.value())
                        .build(),HttpStatus.OK
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@RequestBody BuildingRequestDTO buildingRequestDTO, @PathVariable int id) {
        buildingService.delete(buildingRequestDTO,id);
        return new ResponseEntity<>(
                HttpStatus.NO_CONTENT
        );
    }
}
