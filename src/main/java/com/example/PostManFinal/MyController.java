package com.example.PostManFinal;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/product")
public class MyController {

	@Autowired
	private final ProductService productService;
	
	public MyController(ProductService productService) {
		this.productService = productService;
	}
	
	@GetMapping
	public List<Product> getData()
	{
		
		return productService.showData();
		
	}
	
}