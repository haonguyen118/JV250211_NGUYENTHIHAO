package com.ra.services;

import com.ra.exception.HttpConfict;
import com.ra.exception.HttpNotFound;
import com.ra.models.dto.request.BuildingRequestDTO;
import com.ra.models.dto.response.BuildingResDTO;
import com.ra.models.entity.Building;
import com.ra.repositories.BuildingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuildingService {
    private final BuildingRepository buildingRepository;

    private final UploadService uploadService;

   public Page<BuildingResDTO> getAllBuildingByBuildingName(String nameSearch, Pageable pageable) {
        return buildingRepository.getAllByBuildingNameContains(nameSearch,pageable).map(BuildingResDTO::new);
    }

    public BuildingResDTO save (BuildingRequestDTO buildingRequestDTO){
       if(buildingRepository.existsBuildingsByBuildingName(buildingRequestDTO.getBuildingName())){
           throw new HttpConfict("Tên tòa nhà "+ buildingRequestDTO.getBuildingName() +" đã tồn tại");
       }

       String designUrl = "";
       if(buildingRequestDTO.getDesign()!=null && !buildingRequestDTO.getDesign().isEmpty()){
           designUrl = uploadService.uploadFile(buildingRequestDTO.getDesign());
       }
        Building building = Building.builder()
                .buildingName(buildingRequestDTO.getBuildingName())
                .buildingArea(buildingRequestDTO.getBuildingArea())
                .areaUnit(buildingRequestDTO.getAreaUnit())
                .startDate(buildingRequestDTO.getStartDate())
                .time(buildingRequestDTO.getTime())
                .timeUnit(buildingRequestDTO.getTimeUnit())
                .design(designUrl)
                .content(buildingRequestDTO.getContent())
                .status(buildingRequestDTO.getStatus())
                .build();
       Building newBuilding = buildingRepository.save(building);
       return new BuildingResDTO(newBuilding);
    }

    public BuildingResDTO update (BuildingRequestDTO buildingRequestDTO, int id ){
      Building building = buildingRepository.findById(id).orElseThrow(()->new HttpNotFound("Building not found!"));
      if(buildingRepository.existsByBuildingNameAndIdNot(building.getBuildingName(),id)){
          throw new HttpConfict("Tên đã tồn tại");
        }
      String designUrl = building.getDesign();
      if (buildingRequestDTO.getDesign()!=null && !buildingRequestDTO.getDesign().isEmpty()){
          designUrl = uploadService.uploadFile(buildingRequestDTO.getDesign());
      }
      Building newBuilding  = Building.builder()
              .id(id)
              .buildingName(buildingRequestDTO.getBuildingName())
              .buildingArea(buildingRequestDTO.getBuildingArea())
              .areaUnit(buildingRequestDTO.getAreaUnit())
              .startDate(buildingRequestDTO.getStartDate())
              .time(buildingRequestDTO.getTime())
              .timeUnit(buildingRequestDTO.getTimeUnit())
              .design(designUrl)
              .content(buildingRequestDTO.getContent())
              .status(buildingRequestDTO.getStatus())
              .build();
      Building updatedBuilding = buildingRepository.save(newBuilding);
      return new BuildingResDTO(updatedBuilding);
    }

    public void delete (BuildingRequestDTO buildingRequestDTO,int id){
       Building building = buildingRepository.findById(id).orElseThrow(()->new HttpNotFound("Building not found!"));
       if(building.getStatus() == 1 || building.getStatus() == 0){
           building.setStatus(buildingRequestDTO.getStatus());
       }
       buildingRepository.save(building);
    }

}
