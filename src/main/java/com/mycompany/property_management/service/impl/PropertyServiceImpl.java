package com.mycompany.property_management.service.impl;

import com.mycompany.property_management.converter.PropertyConverter;
import com.mycompany.property_management.dto.PropertyDTO;
import com.mycompany.property_management.entity.PropertyEntity;
import com.mycompany.property_management.repository.PropertyRepository;
import com.mycompany.property_management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyServiceImpl implements PropertyService {
    @Autowired
    private PropertyRepository propertyRepository;
    @Autowired
    private PropertyConverter propertyConverter;
    @Override
    public PropertyDTO saveProperty(PropertyDTO propertyDTO) {
        PropertyEntity propertyEntity = propertyConverter.convertDTOtoEntity(propertyDTO);
        propertyEntity = propertyRepository.save(propertyEntity);
        propertyDTO = propertyConverter.convertEntitytoDTO(propertyEntity);
        return propertyDTO;
    }

    @Override
    public List<PropertyDTO> getAllProperties() {
        List<PropertyDTO> propertyDTOList = new ArrayList<>();
        List<PropertyEntity> propertyList = (List<PropertyEntity>)propertyRepository.findAll();
        for (PropertyEntity pe : propertyList){
            PropertyDTO propertyDTO = propertyConverter.convertEntitytoDTO(pe);
            propertyDTOList.add(propertyDTO);
        }
        return propertyDTOList;
    }

    @Override
    public PropertyDTO updateProperty(PropertyDTO propertyDTO, Long propertyId) {
        Optional<PropertyEntity> property = propertyRepository.findById(propertyId);
        PropertyDTO dto = null;
        if(property.isPresent()){
            PropertyEntity propertyEntity = property.get();
            propertyEntity.setTitle(propertyDTO.getTitle());
            propertyEntity.setDescription(propertyDTO.getDescription());
            propertyEntity.setOwnerEmail(propertyDTO.getOwnerEmail());
            propertyEntity.setOwnerName(propertyDTO.getOwnerName());
            propertyEntity.setPrice(propertyDTO.getPrice());
            propertyEntity.setAddress(propertyDTO.getAddress());
            dto = propertyConverter.convertEntitytoDTO(propertyEntity);
            propertyRepository.save(propertyEntity);
        }
        return dto;
    }

    @Override
    public PropertyDTO updatePriceOfProperty(PropertyDTO propertyDTO, Long propertyId) {
        Optional<PropertyEntity> property = propertyRepository.findById(propertyId);
        PropertyDTO propertyDTO1 = null;
        if(property.isPresent()){
            PropertyEntity pe = property.get();
            pe.setPrice(propertyDTO.getPrice());

            propertyDTO1 = propertyConverter.convertEntitytoDTO(pe);
            propertyRepository.save(pe);
        }
        return propertyDTO1;
    }

    @Override
    public void deleteProperty(Long propertyId) {
        propertyRepository.deleteById(propertyId);
    }

    @Override
    public void deleteProperties(List<Long> propertyIds) {
        propertyRepository.deleteAllById(propertyIds);
    }
}
