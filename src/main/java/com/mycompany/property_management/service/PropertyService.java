package com.mycompany.property_management.service;

import com.mycompany.property_management.dto.PropertyDTO;

import java.util.List;

public interface PropertyService {
    public PropertyDTO saveProperty(PropertyDTO propertyDTO);
    public List<PropertyDTO> getAllProperties();
    public PropertyDTO updateProperty(PropertyDTO propertyDTO, Long propertyId);
    public PropertyDTO updatePriceOfProperty(PropertyDTO propertyDTO, Long propertyId);
    public void deleteProperty(Long propertyId);
    public void deleteProperties(List<Long> propertyIds);
}
