package nimap.assig.category.repoCategory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nimap.assig.category.model.category;

@Repository
public interface CategoryRepo extends JpaRepository<category,Integer>{


	 
	public category  findByName(String name);

	
}
