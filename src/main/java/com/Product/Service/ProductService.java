package com.Product.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Product.Dao.ProductDao;
import com.Product.Entity.ProductEntity;

@Service
public class ProductService {
@Autowired
ProductDao md;
public String postAll(ProductEntity a) {
	return md.postAll(a);
}
public String get(Integer a) {
	return md.get(a);
}
public List<ProductEntity>getAll()
{
	return md.getAll();
}
}



