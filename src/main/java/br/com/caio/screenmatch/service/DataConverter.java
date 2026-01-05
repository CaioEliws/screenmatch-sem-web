package br.com.caio.screenmatch.service;

import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class DataConverter implements IDataConverter {
    private ObjectMapper mapper = new ObjectMapper();


    @Override
    public <T> T getData(String json, Class<T> classe) {
        return mapper.readValue(json, classe);
    }
}
