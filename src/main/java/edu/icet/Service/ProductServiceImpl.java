package edu.icet.Service;

import edu.icet.Repository.ProductRepository;
import edu.icet.model.dto.ProductDto;
import edu.icet.model.entity.Product;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository productRepository;

    ModelMapper mapper = new ModelMapper();


    @Override
    public List<ProductDto> getAlldetails() {
        List<Product> productList =  productRepository.findAll();
        List<ProductDto> productDtos = new ArrayList<>();
        for (Product product : productList){
            productDtos.add(mapper.map(product,ProductDto.class));
        }
        return productDtos;
    }

}
