package com.sedena.app.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.sedena.app.daos.IMicroserviceDAO;
import com.sedena.app.entities.product;

@Service
public class ServiceImpl implements IService {
	
	private IMicroserviceDAO dao;
	
	public ServiceImpl(IMicroserviceDAO dao) {
		this.dao=dao;
	}

	@Override
	public boolean insert(product p) {
		if(p.getId()==0) {
			product result=dao.save(p);
			return result!=null;
		}
		return false;
	}

	@Override
	public product selectByName(String name) {
		
		return dao.searchByName(name)
				.orElseThrow();
	}
	
	@Override
	public product selectById(long id) {
		
		return dao.searchById(id)
				.orElseThrow();
	}

	@Override
	public boolean updateById(product p) {
		if(dao.existsById(p.getId())) {
			dao.save(p);
			return true;
		}
		
		throw new NoSuchElementException("producto "+p.getId()+" no existe" );
	}

	@Override
	public List<product> selectAll() {
		return (List<product>)dao.findAll();
	}

	@Override
	public boolean deleteById(long id) {
		if(dao.existsById(id)) {
			dao.deleteById(id);
			return true;
		}
		throw new NoSuchElementException("El producto "+id+" no existe");
	}

}
