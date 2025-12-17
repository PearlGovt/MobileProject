package com.Controller;

import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Entity.CreateEntity;
import com.Entity.EntityClass;
import com.Service.MobileService;

@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping(value = "/mob/api")

public class MobileController {
	
	@Autowired
	MobileService ms;

	@PostMapping(value = "/post", consumes = { "multipart/form-data" })
	public String postval(@ModelAttribute CreateEntity a) throws IOException {
		EntityClass ec = new EntityClass();
		ec.setBrand(a.getBrand());
		ec.setPrice(a.getPrice());
		ec.setSize(a.getSize());
		ec.setColor(a.getColor());
		ec.setImage(a.getImage().getBytes());
		return ms.postval(ec);
	}

	@GetMapping(value = "/gets")
	public List<EntityClass> getpost() {
		return ms.getpost();
	}

	@DeleteMapping(value = "/del/{a}")
	public String getcost(@PathVariable int a) {
		return ms.getcost(a);
	}

	@GetMapping(value = "get/{a}")
	public EntityClass getid(@PathVariable int a) {
		return ms.getid(a);
	}

	@PutMapping(value = "put/{a}")
	public String set(@PathVariable int a, @RequestBody EntityClass e) {
		return ms.set(a, e);
	}


	@GetMapping(value = "/searchByBrand/{brand}")
	public List<EntityClass> getbrand(@PathVariable String brand) {
		return ms.getbrand(brand);
	}

}
