package lesson10.service.impl;

import lesson10.service.Logger;

public class Processing<T> implements Logger<T> {
    @Override
    public void log(T logData) {
        System.out.println("Log: " + logData);
    }


}
