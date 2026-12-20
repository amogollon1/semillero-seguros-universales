package com.semillero.practica1_2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.semillero.practica1_2.entity.MovieResult;

@Repository("movieResultRepository")
public interface MovieResultRepository extends JpaRepository<MovieResult, Long>{

}
