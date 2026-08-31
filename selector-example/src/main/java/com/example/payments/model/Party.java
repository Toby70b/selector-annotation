package com.example.payments.model;

import com.example.selector.GenerateSelector;

/** A payee or payer. Annotated in its own right, so Payment can chain into it. */
@GenerateSelector
public class Party {

    private String name;
    private Agent agent;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Agent getAgent() {
        return agent;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }
}
