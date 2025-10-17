package com.params;

import java.util.HashMap;

public class Params<T>{
    private HashMap<String, T> params;

    public Params(HashMap<String, T> params){
        this.params = params;
    }

    public HashMap<String, T> getParams(){
        return this.params;
    }

    public void addParam(String key, T value){
        this.params.put(key, value);
    }

    public T getParam(String key){
        return this.params.get(key);
    }
}