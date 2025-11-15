package com.Product.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Product.Entity.ProductEntity;
import com.Product.Repository.ProductRepository;

@Repository
public class ProductDao {
@Autowired
ProductRepository mr;
public String postAll(ProductEntity a) {
	mr.save(a);
	return "Saved Successfully";
}
public String get(Integer a) {
	mr.deleteById(a);
	return "Delete Successfully";
}
public List<ProductEntity> getAll() {
	return mr.findAll();
}

}



