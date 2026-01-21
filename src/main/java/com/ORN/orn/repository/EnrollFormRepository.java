package com.ORN.orn.repository;




import com.ORN.orn.model.EnrollForm;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollFormRepository extends JpaRepository<EnrollForm, String> {}
