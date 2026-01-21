package com.ORN.orn.dto.response;


import com.ORN.orn.model.Franchise;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FranchiseResponse {
    private String message;
    private Franchise data;
}
