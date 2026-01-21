package com.ORN.orn.dto.response;


import com.ORN.orn.model.Subscriber;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubscriberResponse {
    private String message;
    private Subscriber data;
}

