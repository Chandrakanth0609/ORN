package com.ORN.orn.service;


import com.ORN.orn.dto.request.SubscriberRequest;
import com.ORN.orn.dto.response.SubscriberResponse;
import com.ORN.orn.model.Subscriber;
import com.ORN.orn.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SubscriberService {

    @Autowired
    private SubscriberRepository repo;

    public SubscriberResponse submitSubscriber(SubscriberRequest request) {
        Subscriber sub = new Subscriber();
        sub.setEmail(request.getEmail());

        Subscriber saved = repo.save(sub);

        return SubscriberResponse.builder()
                .message("Subscriber information submitted successfully!")
                .data(saved)
                .build();
    }
}
