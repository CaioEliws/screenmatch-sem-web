package br.com.caio.screenmatch.service;

public interface IDataConverter {
    <T> T getData(String json,  Class<T> classe);
}
