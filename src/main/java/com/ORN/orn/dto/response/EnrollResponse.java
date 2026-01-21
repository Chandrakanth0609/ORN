package com.ORN.orn.dto.response;


import com.ORN.orn.model.EnrollForm;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnrollResponse {
    private String message;
    private EnrollForm data;
}
