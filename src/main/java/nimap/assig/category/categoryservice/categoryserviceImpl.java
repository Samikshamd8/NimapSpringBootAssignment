package nimap.assig.category.categoryservice;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import nimap.assig.category.model.category;
import nimap.assig.category.repoCategory.CategoryRepo;

@Service 
public class categoryserviceImpl implements categoryservice{
	@Autowired
	CategoryRepo crepo;

	@Override
	public boolean addCategory(category c) {
	
		category r=crepo.save(c);
		if(r!=null)
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	

	@Override
	public boolean deleteById(Integer id) {
		Optional<category> o=crepo.findById(id);
		if(o.isPresent())
		{
			crepo.deleteById(id);
			return true;
		}
		else
		{
			return false;
		}
	}

	@Override
	public boolean updateById(String cname, Integer cid) {
	
		Optional<category> o=crepo.findById(cid);
		if(o.isPresent())
		{
			category c=o.get();
			c.setName(cname);
			crepo.save(c);
			return true;
	
		}
		else
		{
			return false;
		}
	}

	@Override
	public category getCatByName(String name) {
		return crepo.findByName(name);
		
	}

	@Override
	public List<category> getAllCategory() {
		
		return crepo.findAll();
	}
}
