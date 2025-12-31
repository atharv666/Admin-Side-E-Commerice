package com.AEC.Admin_E_Comm_Proj.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AEC.Admin_E_Comm_Proj.Model.Product;
import com.AEC.Admin_E_Comm_Proj.Service.ProductService;


@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService service;
    
    @GetMapping("/")
    public String greet(){
        return "Hello World";
    }

    @GetMapping("/products")
    public List<Product> allProducts(){
        return service.getallProducts();
    }

    @PostMapping("/product")
    public ResponseEntity<Product> add(@RequestBody Product P){
        Product savedP = service.addProduct(P);
        return ResponseEntity.ok(savedP);
    }

    @PutMapping("/product/{prodId}")
    public ResponseEntity<String> update(@PathVariable int prodId, @RequestBody Product p){
        Product product = service.updaProduct(prodId, p);

        if(product != null){
            return new ResponseEntity<>("Updates", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Sone Error Occurred on the server side", HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/product/{prodId}")
    public ResponseEntity<String> delete(@PathVariable int prodId){
        Product p = service.getProductByID(prodId);

        if(p != null){
            service.deleteProduct(prodId);
            return new ResponseEntity<>("Deleted Product", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Could Not Delete", HttpStatus.NOT_FOUND);
        }
    }
}