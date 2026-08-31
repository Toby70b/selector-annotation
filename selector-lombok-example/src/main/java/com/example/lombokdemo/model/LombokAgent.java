package com.example.lombokdemo.model;

import com.example.selector.GenerateSelector;
import lombok.Data;

/** Third level down, to prove chaining works through Lombok types at any depth. */
@Data
@GenerateSelector
public class LombokAgent {

    private String bic;
}
