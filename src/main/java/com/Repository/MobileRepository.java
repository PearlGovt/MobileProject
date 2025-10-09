package com.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.Entity.EntityClass;

public interface MobileRepository extends JpaRepository<EntityClass, Integer> {

	@Query(value = "select max(price)from mobiledb.mobiletable ", nativeQuery = true)
	Integer maxprice();

//	@Query(value= "SELECT * FROM mobiledb.mobiletable where price BETWEEN :a and :b ",nativeQuery=true)
//	public List<EntityClass> getval(@Param("a")int a , @Param("b")int b);

//	@Query(value= "SELECT *FROM mobiledb.mobiletable WHERE brand LIKE 's%';",nativeQuery=true)
//	public List<EntityClass> getstr(@Param("a")String a);

	@Query("SELECT e FROM EntityClass e WHERE e.price BETWEEN :a AND :b")
	public List<EntityClass> getval(@Param("a") int a, @Param("b") int b);

	@Query("SELECT e FROM EntityClass e WHERE e.brand LIKE  's%' ")
	public List<EntityClass> getstr(@Param("a") String a);

}


