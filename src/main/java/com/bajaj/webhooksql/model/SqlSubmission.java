package com.bajaj.webhooksql.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SqlSubmission {
    
    @JsonProperty("finalQuery")
    private String finalQuery;

    public SqlSubmission() {
    }

    public SqlSubmission(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    public String getFinalQuery() {
        return finalQuery;
    }

    public void setFinalQuery(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    @Override
    public String toString() {
        return "SqlSubmission{" +
                "finalQuery='" + finalQuery + '\'' +
                '}';
    }
}
