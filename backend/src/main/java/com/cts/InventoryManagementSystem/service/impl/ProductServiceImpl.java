package com.cts.InventoryManagementSystem.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.cts.InventoryManagementSystem.dto.ProductDTO;
import com.cts.InventoryManagementSystem.dto.Response;
import com.cts.InventoryManagementSystem.entity.Category;
import com.cts.InventoryManagementSystem.entity.Product;
import com.cts.InventoryManagementSystem.exceptions.NotFoundException;
import com.cts.InventoryManagementSystem.repository.CategoryRepository;
import com.cts.InventoryManagementSystem.repository.ProductRepository;
import com.cts.InventoryManagementSystem.service.ProductService;

@Service

public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private ProductServiceImpl(ProductRepository productRepository, ModelMapper modelMapper,
			CategoryRepository categoryRepository) {
		super();
		this.productRepository = productRepository;
		this.modelMapper = modelMapper;
		this.categoryRepository = categoryRepository;
	}

	private final CategoryRepository categoryRepository;

    @Override
    public Response saveProduct(ProductDTO productDTO) {

        // 🚨 Check for duplicate name before saving
        checkDuplicateName(productDTO.getName(), null);

        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(()-> new NotFoundException("Category Not Found"));

        // map out product dto to product entity.
        Product productToSave = Product.builder()
                .name(productDTO.getName())
                .price(productDTO.getPrice())
                .stockQuantity(productDTO.getStockQuantity())
                .category(category)
                .build();

        productRepository.save(productToSave);
        return Response.builder()
                .status(200)
                .message("Product successfully saved")
                .build();
    }

    @Override
    public Response updateProduct(ProductDTO productDTO) {

        Product existingProduct = productRepository.findById(productDTO.getProductId())
                .orElseThrow(()-> new NotFoundException("Product Not Found"));

        // 🚨 Check for duplicate name before updating, excluding the current product ID
        checkDuplicateName(productDTO.getName(), productDTO.getProductId());


        if (productDTO.getName() != null && !productDTO.getName().isBlank()){
            existingProduct.setName(productDTO.getName());
        }

        if (productDTO.getPrice() != null && productDTO.getPrice().compareTo(BigDecimal.ZERO) >=0){
            existingProduct.setPrice(productDTO.getPrice());
        }

        if (productDTO.getStockQuantity() != null && productDTO.getStockQuantity() >= 0){
            existingProduct.setStockQuantity(productDTO.getStockQuantity());
        }

        if (productDTO.getCategoryId() != null && productDTO.getCategoryId() > 0){
            Category category = categoryRepository.findById(productDTO.getCategoryId())
                    .orElseThrow(()-> new NotFoundException("Category Not Found"));
            existingProduct.setCategory(category);
        }

        productRepository.save(existingProduct);
        return Response.builder()
                .status(200)
                .message("Product successfully Updated")
                .build();
    }

    // 🚨 FIX: Helper method signature and logic changed to use List<Product>
    private void checkDuplicateName(String name, Long currentProductId) {
        if (name != null && !name.isBlank()) {
            // Fetch ALL products with the matching name (returns List<Product>)
            List<Product> existingProducts = productRepository.findByName(name);

            if (!existingProducts.isEmpty()) {

                // Check if any product in the list has an ID different from the current product ID
                boolean isDuplicate = existingProducts.stream()
                        .anyMatch(product -> {
                            // For Add operation (currentProductId is null), check if any match exists.
                            // For Update operation, check if the matching product is NOT the one being updated.
                            return currentProductId == null || !product.getId().equals(currentProductId);
                        });

                if (isDuplicate) {
                    throw new IllegalArgumentException("Product already exists with this name.");
                }
            }
        }
    }


    @Override
    public Response getAllProducts() {
        List<Product> products = productRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        List<ProductDTO> productDTOS = modelMapper.map(products, new TypeToken<List<ProductDTO>>() {}.getType());
        return Response.builder()
                .status(200)
                .message("success")
                .products(productDTOS)
                .build();
    }

    @Override
    public Response getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Product Not Found"));
        return Response.builder()
                .status(200)
                .message("success")
                .product(modelMapper.map(product, ProductDTO.class))
                .build();
    }

    @Override
    public Response deleteProduct(Long id) {
        productRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Product Not Found"));
        productRepository.deleteById(id);
        return Response.builder()
                .status(200)
                .message("Product successfully deleted")
                .build();
    }
    
    public Response findProductByName(String name)
    {
    	List<Product> products = productRepository.findByName(name);

    	List<ProductDTO> productDTOs = modelMapper.map(
    	        products,
    	        new TypeToken<List<ProductDTO>>() {}.getType()
    	);

    	return Response.builder()
    	        .status(200)
    	        .message("success")
    	        .products(productDTOs)
    	        .build();

    }
}
