package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Entity.EntityClass;
import com.Service.MobileService;
import java.util.List;

@RestController
@RequestMapping(value= "/mob/api")
public class MobileController {
	@Autowired
	MobileService ms;
	@PostMapping(value= "/postvalue")
	public String PostAll(@RequestBody List<EntityClass>a) {
		return ms.PostAll(a);
	}
	
	@GetMapping(value="/mobs")
	public List<EntityClass> getpost(){
		return ms.getpost();
		}
	@DeleteMapping(value="/del/{a}")
	public String getcost(@PathVariable int a) {
		return ms.getcost(a);
	}
	@GetMapping(value="get/{a}")
	public EntityClass getid(@PathVariable int a) {
		return ms.getid(a);
	}
	@PutMapping(value="put/{a}")
	public String set(@PathVariable int a,@RequestBody EntityClass e) {
		return ms.set(a,e);
	}
	
	@PatchMapping(value="patch/{a}")
	public String sets(@PathVariable int a,@RequestBody EntityClass e) {
		return ms.sets(a,e);
	}
	
	@GetMapping(value= "/maxprice")
	public int maxprice() {
		return ms.maxprice();
	}
	
	@GetMapping(value= "getmax/{a}/{b}")
	public List<EntityClass> getval(@PathVariable int a,@PathVariable int b) {
		return ms.getval(a,b);
	}
	
	@GetMapping(value= "getchar/{a}")
	public List<EntityClass> getstr(@PathVariable String a) {
		return ms.getstr(a);
	}
	
//	@GetMapping(value= "/get")
//	public Integer getmaxx(@PathVariable Integer a) {
//		return ms.getmaxx(a);
//	}
	
}


