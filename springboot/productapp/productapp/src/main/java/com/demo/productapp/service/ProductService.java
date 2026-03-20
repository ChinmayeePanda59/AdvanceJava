package com.demo.productapp.service;
import com.demo.productapp.model.Product;
import com.demo.productapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductService {
@Autowired
private ProductRepository repo;
public Product saveStudent(Product s) {
return repo.save(s);
}
public List<Product> getAllProducts() {
return repo.findAll();
}
public Product getProductById(int id) {
return repo.findById(id).orElse(null);
}
public void deleteProduct(int id) {
repo.deleteById(id);
}
}