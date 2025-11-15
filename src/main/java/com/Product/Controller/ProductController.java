package com.Product.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Product.Entity.ProductEntity;
import com.Product.Service.ProductService;

@RestController
@RequestMapping(value="/prod/api")
public class ProductController {
@Autowired
ProductService ms;
@PostMapping(value="/postvalue")
public String postAll(@RequestBody ProductEntity a) {
	return ms.postAll(a);
}
@DeleteMapping(value="/getvalue/{a}")
public String get(@PathVariable Integer a) {
	return ms.get(a);
}
@GetMapping(value="/getvalue")
public List<ProductEntity> getAll()
{
	return ms.getAll();
}
}








