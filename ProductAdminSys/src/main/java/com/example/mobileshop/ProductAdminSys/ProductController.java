package com.example.mobileshop.ProductAdminSys;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;


import com.example.mobileshop.ProductAdminSys.Entities.Product;
import com.example.mobileshop.ProductAdminSys.Services.MobileServ;



@Controller
public class ProductController {
  @Autowired
	private MobileServ mobserv;
	
	@GetMapping("/product")
	public String allProducts(Model m) {
		List<Product> list=mobserv.getAllproduct();
		m.addAttribute("list", list);
      return "product-List.jsp";
	}

	
	    // Show the add product form (GET)
	    @GetMapping("/add")
	    public String showAddForm(Model model) {
	        model.addAttribute("product", new Product());
	        return "Newproduct.html"; 
	    }
	    // Handle form submission (POST)
	    @PostMapping("/add")
	    public String addProduct(@ModelAttribute Product product) {
	        // Save the product to DB
	        mobserv.Add(product);
	        return "redirect:/product";
	    }
	    
	    @GetMapping("/delete")
	    public String deletebyid(){
	        
	        return "delid.html"; 
	    }
	    
	    @PostMapping("/delete")
		public String deleteById(@RequestParam int proid, Model model) {
		     mobserv.Delete(proid);
		    
		    return "redirect:/product";
		}
	    @GetMapping("/update")
	    public String showUpdateForm(@RequestParam int proid, Model model) {
	        Product existingProduct = mobserv.getProductById(proid);
	        if (existingProduct != null) {
	            model.addAttribute("product", existingProduct);
	            return "update-product.html"; // ❌ causes Spring to look in /static
	        } else {
	            return "redirect:/product";
	        }
	    }



	    // Handle the form submission for updating a product
	    @PostMapping("/update")
	    public String updateProduct(@ModelAttribute Product product) {
	        mobserv.updateProduct(product.getProdid(), product);
	        return "redirect:/product"; // redirect to product list after update
	    }

	        @GetMapping("/search")
	        public String showSearchForm() {
	            return "Search.html"; // renders search.html
	        }

	        @PostMapping("/search")
	        public String searchProductById(@RequestParam int proid, Model model) {
	            Product product = mobserv.getProductById(proid);
	            if (product != null) {
	                model.addAttribute("product", product);
	            } else {
	                model.addAttribute("error", "Product not found with ID: " + proid);
	            }
	            return "Search-result.html"; // must match file name exactly
	        }
	    }


