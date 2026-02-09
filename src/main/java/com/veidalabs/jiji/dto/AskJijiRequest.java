package com.veidalabs.jiji.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AskJijiRequest {

    @NotBlank
    @Size(min = 3, max = 500)
    private String query;
}
