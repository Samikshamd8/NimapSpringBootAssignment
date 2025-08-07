package nimap.assig.product.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

import nimap.assig.category.controller.CategoryHomeController;
import nimap.assig.product.model.Product;
import nimap.assig.product.service.ProductService;

@RestController

@RequestMapping(value = "/api/products")

public class ProductHomeController {

	private final ProductService pserv;

	public ProductHomeController(ProductService pserv) {
		this.pserv = pserv;
	}

	@PostMapping(value = "/addProduct")
	public String saveProduct(@RequestBody Product p) {

		System.out.println(p);
		boolean isSaved = pserv.saveProduct(p);
		if (isSaved) {
			return "Product added successfully";
		} else {
			return "Failed to add product";
		}
	}

	@GetMapping(value = "/getallProducts")
	public List<Product> getAllProducts() {
		List<Product> productList = pserv.getAllProduct();
		if (productList != null && !productList.isEmpty()) {
			return productList; // List<Product>
		} else {
			return null;
		}
	}

	@DeleteMapping(value = "/delete/{pid}")
	public String deleteById(@PathVariable("pid") Integer id) {
		boolean b = pserv.deleteById(id);
		if (b) {
			return "Record deleted";
		} else {
			return "Record Not Found";
		}
	}

	// dynamic update using sql
	
	@PutMapping(value = "/update/{pname}/{pprice}/{pid}")
	public String updateById(@PathVariable("pname") String pname, @PathVariable("pprice") String pprice,
			@PathVariable("pid") Integer pid) {
		int b = pserv.isUpdate(pname, pprice, pid);
		if (b > 0) {
			return "Record is updated";
		} else {
			return "Record not updated";
		}
	}

}
