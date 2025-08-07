package nimap.assig.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import nimap.assig.product.model.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{
   //in this query table name use in Mapped Pojo class name name and 
   //and column name pojo class field name not use table field
	@Transactional
	@Modifying
	@Query("UPDATE Product p SET p.pname = :pname, p.price = :pprice WHERE p.pid = :pid")
	public int isUpdate(@Param("pname") String pname, @Param("pprice") String pprice, @Param("pid") Integer pid);

}
