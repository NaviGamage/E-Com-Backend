package edu.icet.Service;

import edu.icet.model.dto.ProductDto;
import edu.icet.model.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ProductService {

    List<ProductDto>getAlldetails();
}
