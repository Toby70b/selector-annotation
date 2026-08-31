package com.example.lombokdemo.model;

import com.example.selector.GenerateSelector;
import lombok.Data;

/** Nested Lombok model. Annotated in its own right, which is what lets Payment chain into it. */
@Data
@GenerateSelector
public class LombokParty {

    private String name;
    private LombokAgent agent;
}
