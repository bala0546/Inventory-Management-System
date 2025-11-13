package com.cts.InventoryManagementSystem.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.cts.InventoryManagementSystem.dto.Response;
import com.cts.InventoryManagementSystem.dto.SupplierDTO;
import com.cts.InventoryManagementSystem.entity.Supplier;
import com.cts.InventoryManagementSystem.exceptions.NotFoundException;
import com.cts.InventoryManagementSystem.repository.SupplierRepository;
import com.cts.InventoryManagementSystem.service.SupplierService;

import java.util.List;
import java.util.Optional; // ⚠️ Required for findByEmail/findByMobileNumber

@Service
@RequiredArgsConstructor
@Slf4j
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;
    private final ModelMapper modelMapper;

    public SupplierServiceImpl(SupplierRepository supplierRepository, ModelMapper modelMapper) {
		super();
		this.supplierRepository = supplierRepository;
		this.modelMapper = modelMapper;
	}

	@Override
    public Response addSupplier(SupplierDTO supplierDTO) {

        // 1. 🆕 Check for duplicates before saving (no current ID, so pass null)
        checkDuplicateFields(supplierDTO.getEmail(), supplierDTO.getMobileNumber(), supplierDTO.getName(), null);

        Supplier supplierToSave = modelMapper.map(supplierDTO, Supplier.class);
        supplierRepository.save(supplierToSave);

        return Response.builder()
                .status(200)
                .message("Supplier added successfully")
                .build();
    }

    @Override
    public Response updateSupplier(Long id, SupplierDTO supplierDTO) {

        Supplier existingSupplier = supplierRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Supplier Not Found"));

        // 2. 🆕 Check for duplicates before updating (pass current ID to exclude it)
        checkDuplicateFields(supplierDTO.getEmail(), supplierDTO.getMobileNumber(), supplierDTO.getName(), id);

        // Update Name and Address
        if (supplierDTO.getName() != null) existingSupplier.setName(supplierDTO.getName());
        if (supplierDTO.getAddress() != null) existingSupplier.setAddress(supplierDTO.getAddress());

        // Update Email and Mobile Number
        if (supplierDTO.getEmail() != null) existingSupplier.setEmail(supplierDTO.getEmail());
        if (supplierDTO.getMobileNumber() != null) existingSupplier.setMobileNumber(supplierDTO.getMobileNumber());

        supplierRepository.save(existingSupplier);

        return Response.builder()
                .status(200)
                .message("Supplier Successfully Updated")
                .build();
    }

    // 🆕 Helper method to check unique and near-unique fields
    private void checkDuplicateFields(String email, String mobileNumber, String name, Long currentSupplierId) {

        // 1. Check Email duplication (Strict UNIQUE constraint)
        Optional<Supplier> emailSupplier = supplierRepository.findByEmail(email);
        if (emailSupplier.isPresent() && !emailSupplier.get().getId().equals(currentSupplierId)) {
            throw new IllegalArgumentException("Email address already exists for another supplier.");
        }

        // 2. Check Mobile Number duplication (Strict UNIQUE constraint)
        Optional<Supplier> mobileSupplier = supplierRepository.findByMobileNumber(mobileNumber);
        if (mobileSupplier.isPresent() && !mobileSupplier.get().getId().equals(currentSupplierId)) {
            throw new IllegalArgumentException("Mobile number already exists for another supplier.");
        }

        // 3. Check Name duplication (User-defined unique check)
        List<Supplier> suppliersWithSameName = supplierRepository.findByName(name);

        if (!suppliersWithSameName.isEmpty()) {
            // Check if any supplier with the same name is NOT the one currently being updated
            boolean isDuplicate = suppliersWithSameName.stream()
                    .anyMatch(supplier -> !supplier.getId().equals(currentSupplierId));

            if (isDuplicate) {
                throw new IllegalArgumentException("Supplier already exists with this name.");
            }
        }
    }


    @Override
    public Response getAllSuppliers() {
        // ... (omitted for brevity)
        List<Supplier> categories = supplierRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        List<SupplierDTO> supplierDTOS = modelMapper.map(categories, new TypeToken<List<SupplierDTO>>() {}.getType());
        return Response.builder()
                .status(200)
                .message("success")
                .suppliers(supplierDTOS)
                .build();
    }

    @Override
    public Response getSupplierById(Long id) {
        // ... (omitted for brevity)
        Supplier supplier = supplierRepository.findById(id).orElseThrow(()-> new NotFoundException("Supplier Not Found"));
        SupplierDTO supplierDTO = modelMapper.map(supplier, SupplierDTO.class);
        return Response.builder()
                .status(200)
                .message("success")
                .supplier(supplierDTO)
                .build();
    }

    @Override
    public Response deleteSupplier(Long id) {
        // ... (omitted for brevity)
        supplierRepository.findById(id).orElseThrow(()-> new NotFoundException("Supplier Not Found"));
        supplierRepository.deleteById(id);
        return Response.builder()
                .status(200)
                .message("Supplier Successfully Deleted")
                .build();
    }
}