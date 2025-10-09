package com.Dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.Entity.EntityClass;
import com.Repository.MobileRepository;

@Repository
public class MobileDao {
	@Autowired
	MobileRepository mr;

	public String PostAll(List<EntityClass> a) {
		mr.saveAll(a);
		return "Saved Successfully";
	}

	public List<EntityClass> getpost() {
		return mr.findAll();
	}

	public String getcost(int a) {
		mr.deleteById(a);
		return "deleted successfully";
	}

	public EntityClass getid(int a) {
		return mr.findById(a).orElse(null);
	}

	public String set(int a, EntityClass es) {
		EntityClass e = mr.findById(a).get();
		e.setBrand(es.getBrand());
		e.setPrice(es.getPrice());
		e.setSize(es.getSize());
		e.setColor(es.getColor());
		mr.save(e);
		return "update successfully";

	}

	public String sets(int a, EntityClass e) {
		EntityClass f = mr.findById(a).get();
		f.setBrand(e.getBrand());
		mr.save(f);
		return "Updated successfully";
	}

	public int maxprice() {
		return mr.maxprice();
	}

	public List<EntityClass> getval(int a, int b) {
		return mr.getval(a, b);
	}

	public List<EntityClass> getstr(String a) {
		return mr.getstr(a);
	}
}
