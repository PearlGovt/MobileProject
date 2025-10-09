package com.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Dao.MobileDao;
import com.Entity.EntityClass;

@Service
public class MobileService {
	@Autowired
	MobileDao md;

	public String PostAll(List<EntityClass> a) {
		return md.PostAll(a);
	}

	public List<EntityClass> getpost() {
		return md.getpost();
	}

	public String getcost(int a) {
		return md.getcost(a);
	}

	public EntityClass getid(int a) {
		return md.getid(a);
	}

	public String set(int a, EntityClass e) {
		return md.set(a, e);
	}

	public String sets(int a, EntityClass e) {
		return md.sets(a, e);
	}

	public int maxprice() {
		return md.maxprice();
	}

	public List<EntityClass> getval(int a, int b) {
		return md.getval(a, b);
	}

	public List<EntityClass> getstr(String a) {
		return md.getstr(a);
	}

	public Integer getmaxx() {
		return md.getpost().stream().map(x -> x.getPrice()).max(Comparable::compareTo).get();
	}

}


