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


	public String postval(EntityClass a) {
		return md.postval(a);
	}

	public List<EntityClass> getbrand(String brand) {
		return md.getbrand(brand);
	}
}


