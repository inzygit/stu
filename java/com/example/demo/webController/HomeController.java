package com.example.demo.webController;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.HomeDto;
import com.example.demo.model.HomeModel;
import com.example.demo.repositoryInt.HomeRepositoryInt;
import com.example.demo.serviceImpl.HomeServiceImpl;

@RestController
public class HomeController {
	
	@Autowired
	public HomeServiceImpl homeServiceImpl;

	@GetMapping("/get")
	public String getMethod() {
		return homeServiceImpl.meth();
	}
	
	@PostMapping("/save")
	public HomeModel saveData(@RequestBody HomeDto homeDto){
		return homeServiceImpl.saveData(homeDto);
	}
	
	@GetMapping("/getAllData")
	public List<HomeDto> getAllData(){
		return homeServiceImpl.getAllData();
	}
	

}
