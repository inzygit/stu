package com.example.demo.repositoryInt;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.HomeModel;


@Repository
public interface HomeRepositoryInt extends JpaRepository<HomeModel, Long> {

}
