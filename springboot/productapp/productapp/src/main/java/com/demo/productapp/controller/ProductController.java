package com.demo.productapp.controller;
import com.demo.productapp.model.Product;
import com.demo.productapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/products")
public class ProductController {
@Autowired
private ProductService service;
@PostMapping
public Product addStudent(@RequestBody Product s) {
return service.saveProduct(s);
}
@GetMapping
public List<Product> getAll() {
return service.getAllProducts();
}
@GetMapping("/{id}")
public Product getById(@PathVariable int id) {
return service.getProductById(id);
}
@DeleteMapping("/{id}")
public String delete(@PathVariable int id) {
service.deleteProduct(id);
return "Deleted successfully";
}
}