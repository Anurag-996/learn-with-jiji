package com.veidalabs.jiji.dto;

import java.util.List;

import com.veidalabs.jiji.entity.Resource;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class AskJijiResponse {
    private String answer;
    private List<Resource> resources;
}
