package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nt.entity.Sheep;
import com.nt.exception.NotFoundException;
import com.nt.repositary.SheepRepository;

import lombok.RequiredArgsConstructor;
import net.bytebuddy.asm.Advice.Return;

@Service
@RequiredArgsConstructor
public class SheepServiceImpl implements ISheepService
{
	
	public final SheepRepository repository;

	//save Sheep
	@Override
	public Sheep saveSheep(Sheep sheep) {
		return repository.save(sheep);
	}

	//get  all the sheeo
	@Override
	public List<Sheep> getAllSheep() {
		
		return repository.findAll();
	}
//Find By Id
	@Override
	public Sheep getSheepById(Integer sId) {
		Optional<Sheep> optional = repository.findById(sId);
		
		if(optional.isPresent())
		{
			return optional.get();
		}
		else
		{
			 throw new NotFoundException("Invalid Id");
		}	
	}
	//delete By Id
	 @Override
	public String deleteSheep(Integer sId) {
		 Optional<Sheep> optional = repository.findById(sId);
		 if(optional.isPresent())
		 {
			 repository.delete(optional.get());
			 return "Sheep Deleted Seccesfully"; 
		 }
		 else
		 {
			 throw new NotFoundException("Invalid Id"); 
		 }
	}
	 
	 
	
	
	
	
	
	
	

}
