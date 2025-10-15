package com.example.mobileshop.ProductAdminSys.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mobileshop.ProductAdminSys.Entities.Product;
import com.example.mobileshop.ProductAdminSys.Repository.MobileRepo;
@Service
public class MobileServ {
	@Autowired
	private MobileRepo mobrepo;
	
	public List<Product> getAllproduct(){
		return mobrepo.findAll();
	}

	public void Add(Product prdt) {
		mobrepo.save(prdt);
		
	}
	public void  Delete(int proid) {
		mobrepo.deleteById(proid);
	}
	 public void updateProduct(int productId, Product updatedProduct) {
	        Optional<Product> existing = mobrepo.findById(productId);
	        if (existing.isPresent()) {
	            Product product = existing.get();
	            product.setModel_name(updatedProduct.getModel_name());
	            product.setBrand(updatedProduct.getBrand());
	            product.setPrice(updatedProduct.getPrice());
	            product.setStock_quantity(updatedProduct.getStock_quantity());
	            product.setFeatures(updatedProduct.getFeatures());
	            product.setWarranty_period(updatedProduct.getWarranty_period());
	            mobrepo.save(product);
	        }
	    }

	    // ✅ Search product by ID
	    public Product getProductById(int productId) {
	        return mobrepo.findById(productId).orElse(null);
	    }
//	    public List<Product> getProductsByBrand(String brand) {
//	        return mobrepo.findByBrand(brand);
//	    }
}


