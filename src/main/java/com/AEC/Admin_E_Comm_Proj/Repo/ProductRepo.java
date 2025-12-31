package com.AEC.Admin_E_Comm_Proj.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AEC.Admin_E_Comm_Proj.Model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>{
    
}
