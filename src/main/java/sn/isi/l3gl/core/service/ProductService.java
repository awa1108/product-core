package sn.isi.l3gl.core.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.isi.l3gl.core.entity.Product;
import sn.isi.l3gl.core.repository.ProductRepository;

import java.util.List;
//0.0.0.1snapshot

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Ajouter un produit
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // Ajouter cette méthode
    public List<Product> listProducts() {
        return productRepository.findAll();
    }
    public Product updateQuantity(Long id, int quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setQuantity(quantity);
        return productRepository.save(product);
    }

    public long countLowStockProducts() {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getQuantity() <= 5)
                .count();
    }

}