package com.nt.repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Sheep;

@Repository
public interface SheepRepository extends  JpaRepository<Sheep, Integer>
{

}
