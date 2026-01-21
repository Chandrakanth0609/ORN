package com.ORN.orn.service;




import com.ORN.orn.dto.request.EnrollRequest;
import com.ORN.orn.dto.response.EnrollResponse;
import com.ORN.orn.model.EnrollForm;
import com.ORN.orn.repository.EnrollFormRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EnrollService {

    @Autowired
    private EnrollFormRepository repo;

    public EnrollResponse submitEnrollForm(EnrollRequest request) {
        EnrollForm form = new EnrollForm();
        form.setName(request.getName());
        form.setEmail(request.getEmail());
        form.setContact(request.getContact());

        EnrollForm saved = repo.save(form);

        return EnrollResponse.builder()
                .message("Enroll form submitted successfully!")
                .data(saved)
                .build();
    }
}
