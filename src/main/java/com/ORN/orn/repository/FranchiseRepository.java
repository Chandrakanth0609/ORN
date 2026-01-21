package com.ORN.orn.repository;

import com.ORN.orn.model.Franchise;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FranchiseRepository extends JpaRepository<Franchise, String> {}
