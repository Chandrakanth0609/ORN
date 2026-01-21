package com.ORN.orn.service;


import com.ORN.orn.dto.request.FranchiseRequest;
import com.ORN.orn.dto.response.FranchiseResponse;
import com.ORN.orn.model.Franchise;
import com.ORN.orn.repository.FranchiseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FranchiseService {

    @Autowired
    private FranchiseRepository repo;

    public FranchiseResponse submitFranchiseForm(FranchiseRequest request) {
        Franchise franchise = new Franchise();
        franchise.setFullname(request.getFullname());
        franchise.setEmail(request.getEmail());
        franchise.setPhone(request.getPhone());
        franchise.setAddress(request.getAddress());

        Franchise saved = repo.save(franchise);

        return FranchiseResponse.builder()
                .message("Franchise information submitted successfully!")
                .data(saved)
                .build();
    }
}
