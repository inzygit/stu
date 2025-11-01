package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.HomeDto;
import com.example.demo.model.HomeModel;
import com.example.demo.repositoryImpl.HomeRepositoryImpl;
import com.example.demo.repositoryInt.HomeRepositoryInt;

@Service
public class HomeServiceImpl {
	
	@Autowired
	public HomeRepositoryInt homeRepositoryInt;
	
	@Autowired
	public HomeRepositoryImpl homeRepositoryImpl;
	
	public String meth() {
		return "Applicaton Running";
	}
	
	public HomeModel saveData(HomeDto homeDto) {
		HomeModel homeModel = new HomeModel();
		homeModel.setAge(homeDto.getAge());
		homeModel.setName(homeDto.getName());
		homeModel.setId(homeDto.getId());
		return homeRepositoryInt.save(homeModel);
	}
	
	public List<HomeDto> getAllData() {
		return homeRepositoryImpl.findAll().stream().map(this::frameHomeResponse)
				.collect(Collectors.toList());
		}
	
	public HomeDto frameHomeResponse(HomeModel homeModel) {
		HomeDto homeDto = new HomeDto();
		homeDto.setId(homeModel.getId());
		homeDto.setAge(homeModel.getAge());
		homeDto.setName(homeModel.getName());
		return homeDto;
	}
}
