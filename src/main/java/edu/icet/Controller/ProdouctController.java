package edu.icet.Controller;

import edu.icet.Service.ProductService;
import edu.icet.model.dto.ProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/product")
@CrossOrigin(origins = "*")

public class ProdouctController {

    @Autowired
    ProductService productService;

    @GetMapping("/all")
    public List<ProductDto> getdetails(){
        List<ProductDto> productList = productService.getAlldetails();
        return productList;

    }

}
