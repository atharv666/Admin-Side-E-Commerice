package com.AEC.Admin_E_Comm_Proj.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AEC.Admin_E_Comm_Proj.Model.Product;
import com.AEC.Admin_E_Comm_Proj.Repo.ProductRepo;


@Service
public class ProductService {

    @Autowired
    ProductRepo repo;
    
    public List<Product> getallProducts(){
        return repo.findAll();
    }

    public Product getProductByID(int id){
        return repo.findById(id).get();
    }

    public Product addProduct(Product p){
        return repo.save(p);
    }

    public Product updaProduct(int id, Product p){
        Product p1 = getProductByID(id);
        
        if(p1 == null){
            return null;
        }
        
        p1.setName(p.getName());
        p1.setDescription(p.getDescription());
        p1.setQuantity(p.getQuantity());
        p1.setReleasedate(p.getReleasedate());
        p1.setPrice(p.getPrice());

        return repo.save(p1);
    }

    public void deleteProduct(int id){
        repo.deleteById(id);
    }
}
