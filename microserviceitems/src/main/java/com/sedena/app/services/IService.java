package com.sedena.app.services;

import java.util.List;

import com.sedena.app.entities.product;

public interface IService {	
	boolean insert (product p);
	product selectByName(String name);
	product selectById(long id);
	boolean updateById(product p);
	List<product> selectAll();
	boolean deleteById(long id);

}