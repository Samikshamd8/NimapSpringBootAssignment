package nimap.assig.category.categoryservice;

import java.util.List;


import nimap.assig.category.model.category;

public interface categoryservice {

	boolean addCategory(category c);

	
	boolean deleteById(Integer id);

	boolean updateById(String cname, Integer cid);

	category getCatByName(String name);

	List<category> getAllCategory();

}
